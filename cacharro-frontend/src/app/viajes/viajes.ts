import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef, signal, computed } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Viajes } from '../entidades/viajes';
import { ViajesService } from '../servicios/viajes';
import { UsuarioService } from '../servicios/usuario';
import { AdministradorService } from '../servicios/administrador';
import { DestinoService } from '../servicios/destino';

interface ReservaFormulario {
  nombre: string;
  apellidos: string;
  cedula: string;
  telefono: string;
  fechaNacimiento: string;
}

@Component({
  selector: 'app-viajes',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './viajes.html',
  styleUrl: './viajes.css',
})
export class ViajesComponent implements OnInit {
  viajes = signal<Viajes[]>([]);
  puestosOcupadosPorViaje = signal<Map<number, number>>(new Map());

  filtroDestino = signal('');
  filtroFecha = signal('');

  destinoBusqueda = '';
  fechaBusqueda = '';

  mostrarModalReserva = false;
  viajeSeleccionado: Viajes | null = null;
  tarifaSeleccionada: number = 0;

  reservaForm: ReservaFormulario = {
    nombre: '',
    apellidos: '',
    cedula: '',
    telefono: '',
    fechaNacimiento: '',
  };

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(
    private servicioViajes: ViajesService,
    private usuarioService: UsuarioService,
    private adminService: AdministradorService,
    private destinoService: DestinoService
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarV();
    }
  }

  private listarV() {
    this.servicioViajes.obtenerViajes().subscribe(dato => {
      this.viajes.set(dato);
      this.cargarPuestosOcupados();
      this.cdr.detectChanges();
    });
  }

  cargarPuestosOcupados() {
    this.viajes().forEach(viaje => {
      this.adminService.obtenerReservasPorViaje(viaje.idViaje).subscribe({
        next: (reservas: any[]) => {
          const ocupados = reservas.length;
          this.puestosOcupadosPorViaje.update(map => {
            map.set(viaje.idViaje, ocupados);
            return map;
          });
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error('Error al cargar puestos ocupados:', err);
        }
      });
    });
  }

  getPuestosOcupados(idViaje: number): number {
    return this.puestosOcupadosPorViaje().get(idViaje) || 0;
  }

  getPuestosDisponibles(viaje: Viajes): number {
    const ocupados = this.getPuestosOcupados(viaje.idViaje);
    const capacidad = viaje.idAutomovil?.capacidad || viaje.puestosDisponibles || 0;
    return capacidad - ocupados;
  }

  viajesFiltrados = computed(() => {
    const destino = this.filtroDestino();
    const fecha = this.filtroFecha();

    return this.viajes().filter(v => {
      const nombreDestino = (v.idDestino?.nombreDestino || '').toLowerCase();
      const coincideDestino = !destino || nombreDestino.includes(destino);
      const coincideFecha = !fecha || v.fecha === fecha;
      return coincideDestino && coincideFecha;
    });
  });

  paginaActual = signal(1);
  itemsPorPagina = 3;

  datosPaginados = computed(() => {
    const inicio = (this.paginaActual() - 1) * this.itemsPorPagina;
    const fin = inicio + this.itemsPorPagina;
    return this.viajesFiltrados().slice(inicio, fin);
  });

  totalPaginas = computed(() =>
    Math.max(1, Math.ceil(this.viajesFiltrados().length / this.itemsPorPagina))
  );

  cambiarPagina(nuevaPagina: number) {
    if (nuevaPagina >= 1 && nuevaPagina <= this.totalPaginas()) {
      this.paginaActual.set(nuevaPagina);
    }
  }

  buscarV() {
    this.filtroDestino.set(this.destinoBusqueda.trim().toLowerCase());
    this.filtroFecha.set(this.fechaBusqueda.trim());
    this.paginaActual.set(1);
  }

  abrirReserva(v: Viajes) {
    this.viajeSeleccionado = v;
    this.tarifaSeleccionada = v.idDestino?.tarifaDestino || 0;
    this.reservaForm = {
      nombre: '',
      apellidos: '',
      cedula: '',
      telefono: '',
      fechaNacimiento: '',
    };
    this.mostrarModalReserva = true;
  }

  cerrarReserva() {
    this.mostrarModalReserva = false;
    this.viajeSeleccionado = null;
    this.tarifaSeleccionada = 0;
  }

  hacerReserva() {
    const nombre = this.reservaForm.nombre.trim();
    const apellidos = this.reservaForm.apellidos.trim();
    const cedula = this.reservaForm.cedula.trim();
    const telefono = this.reservaForm.telefono.trim();
    const fechaNacimiento = this.reservaForm.fechaNacimiento.trim();

    if (!nombre || !apellidos || !cedula || !telefono || !fechaNacimiento) {
      alert('Completa todos los datos de la reserva.');
      return;
    }

    if (!this.viajeSeleccionado || !this.viajeSeleccionado.idViaje) {
      alert('Error: No hay un viaje seleccionado.');
      return;
    }

    if (this.tarifaSeleccionada <= 0) {
      alert('Error: Tarifa no disponible para este destino.');
      return;
    }

    const destinoNombre = this.viajeSeleccionado.idDestino?.nombreDestino || 'Desconocido';

    const usuarioData = {
      nombre: nombre,
      apellidos: apellidos,
      cedula: cedula,
      telefono: telefono,
      fechaNacimiento: fechaNacimiento
    };

    this.usuarioService.guardar(usuarioData).subscribe({
      next: (usuarioGuardado: any) => {
        const idUsuario = usuarioGuardado.idUsuario;
        
        const reservaData = {
          idUsuario: idUsuario,
          idAdministrador: 1,
          idViaje: this.viajeSeleccionado!.idViaje,
          totalPagar: this.tarifaSeleccionada
        };

        this.adminService.realizarReservacion(reservaData).subscribe({
          next: (respuesta: any) => {
            const mensaje = respuesta.mensaje || 'Reserva realizada exitosamente';
            const puesto = respuesta.puestoAsignado;
            const total = respuesta.totalPagar;
            alert(`${mensaje}\nDestino: ${destinoNombre}\nPuesto asignado: ${puesto}\nTotal a pagar: $${total}`);
            this.cerrarReserva();
            this.listarV();
          },
          error: (err) => {
            console.error(err);
            alert('Error al crear la reserva');
          }
        });
      },
      error: (err) => {
        console.error(err);
        alert('Error al guardar el usuario');
      }
    });
  }
}