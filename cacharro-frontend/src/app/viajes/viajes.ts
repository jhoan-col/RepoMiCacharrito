import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef, signal, computed } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Viajes } from '../entidades/viajes';
import { ViajesService } from '../servicios/viajes';

<<<<<<< HEAD
=======
interface ReservaFormulario {
  nombre: string;
  apellidos: string;
  cedula: string;
  telefono: string;
  fechaNacimiento: string;
  destinoElegido: string;
  viajeSeleccionado: string;
  puestoAsignado: string;
  totalPagar: number;
}

>>>>>>> Sebastian
@Component({
  selector: 'app-viajes',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './viajes.html',
  styleUrl: './viajes.css',
})
export class ViajesComponent implements OnInit {
  viajes = signal<Viajes[]>([]);
<<<<<<< HEAD
  viaje: any = new Viajes();
  tipo: number = 1;
  filtroDestino: string = '';
  filtroFecha: string = '';
=======

  filtroDestino = '';
  filtroFecha = '';

  destinoBusqueda = '';
  fechaBusqueda = '';

  mostrarModalReserva = false;
  viajeSeleccionado: Viajes | null = null;

  reservaForm: ReservaFormulario = {
    nombre: '',
    apellidos: '',
    cedula: '',
    telefono: '',
    fechaNacimiento: '',
    destinoElegido: '',
    viajeSeleccionado: '',
    puestoAsignado: 'Pendiente',
    totalPagar: 0,
  };
>>>>>>> Sebastian

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(private servicioViajes: ViajesService) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarV();
    }
  }

  private listarV() {
    this.servicioViajes.obtenerViajes().subscribe(dato => {
      this.viajes.set(dato);
<<<<<<< HEAD
      console.log(dato);
      this.cdr.detectChanges();
    });
    console.log(this.viajes);
  }

=======
      this.cdr.detectChanges();
    });
  }

  viajesFiltrados = computed(() => {
    const destino = this.filtroDestino.trim().toLowerCase();
    const fecha = this.filtroFecha.trim();

    return this.viajes().filter(v => {
      const nombreDestino = (v.idDestino?.nombre || '').toLowerCase();
      const coincideDestino = !destino || nombreDestino.includes(destino);
      const coincideFecha = !fecha || v.fecha === fecha;
      return coincideDestino && coincideFecha;
    });
  });

>>>>>>> Sebastian
  paginaActual = signal(1);
  itemsPorPagina = 3;

  datosPaginados = computed(() => {
    const inicio = (this.paginaActual() - 1) * this.itemsPorPagina;
    const fin = inicio + this.itemsPorPagina;
<<<<<<< HEAD
    return this.viajes().slice(inicio, fin);
  });

  totalPaginas = computed(() =>
    Math.ceil(this.viajes().length / this.itemsPorPagina)
=======
    return this.viajesFiltrados().slice(inicio, fin);
  });

  totalPaginas = computed(() =>
    Math.max(1, Math.ceil(this.viajesFiltrados().length / this.itemsPorPagina))
>>>>>>> Sebastian
  );

  cambiarPagina(nuevaPagina: number) {
    if (nuevaPagina >= 1 && nuevaPagina <= this.totalPaginas()) {
      this.paginaActual.set(nuevaPagina);
    }
  }

<<<<<<< HEAD
  abrirModal() {
    const modal = document.getElementById('registro');
    if (modal != null) modal.style.display = 'block';
  }

  cerrarModal() {
    this.viaje = new Viajes();
    const modal = document.getElementById('registro');
    if (modal != null) modal.style.display = 'none';
    this.tipo = 1;
  }

  guardarV() {
    for (let v in this.viaje) {
      if (this.viaje[v] == null) {
        alert('ups, faltan datos');
        return;
      } else {
        this.servicioViajes.guardarViaje(this.viaje).subscribe(dato => {
          console.log(dato);
          this.cerrarModal();
          this.listarV();
        });
      }
    }
  }

  actualizarV(v: Viajes) {
    this.tipo = 0;
    this.viaje = v;
    this.abrirModal();
  }

  eliminarV(idViaje: number) {
    this.servicioViajes.eliminarViaje(idViaje).subscribe(dato => {
      console.log(dato);
      this.listarV();
    });
  }

  buscarV() {
    const idViaje = Number((document.getElementById('idViaje') as HTMLInputElement).value);
    this.servicioViajes.buscarViaje(idViaje).subscribe(dato => {
      this.viaje = dato;
      this.tipo = 2;
      this.abrirModal();
      this.cdr.detectChanges();
    });
=======
  buscarV() {
    this.filtroDestino = this.destinoBusqueda.trim();
    this.filtroFecha = this.fechaBusqueda;
    this.paginaActual.set(1);
  }

  abrirReserva(v: Viajes) {
    this.viajeSeleccionado = v;
    this.reservaForm = {
      nombre: '',
      apellidos: '',
      cedula: '',
      telefono: '',
      fechaNacimiento: '',
      destinoElegido: v.idDestino?.nombre || '',
      viajeSeleccionado: String(v.idViaje),
      puestoAsignado: 'Pendiente',
      totalPagar: 0,
    };
    this.mostrarModalReserva = true;
  }

  cerrarReserva() {
    this.mostrarModalReserva = false;
    this.viajeSeleccionado = null;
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

    alert('Tu reserva ha sido realizada correctamente.');
    this.cerrarReserva();
>>>>>>> Sebastian
  }
}