import { CommonModule } from '@angular/common';
import { Component, ChangeDetectorRef, OnInit, signal, inject, PLATFORM_ID } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { isPlatformBrowser } from '@angular/common';
import { AdministradorService } from '../servicios/administrador';
import { ReservaService } from '../servicios/reserva';
import { UsuarioService } from '../servicios/usuario';
import { ViajesService } from '../servicios/viajes';

@Component({
  selector: 'app-administrador',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './administrador.html',
  styleUrls: ['./administrador.css'],
})
export class AdministradorComponent implements OnInit {
  reservas = signal<any[]>([]);
  viajesDisponibles: any[] = [];

  mostrarModalReserva = false;
  mostrarModalEditar = false;
  mostrarModalUsuariosAutomovil = false;
  reservaEditando: any = null;

  idAutomovilBusqueda: number = 0;
  viajesAutomovil: any[] = [];
  usuariosViaje: any[] = [];

  nuevaReserva = {
    nombre: '',
    apellidos: '',
    cedula: '',
    telefono: '',
    fechaNacimiento: '',
    idViaje: null
  };

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(
    private adminService: AdministradorService,
    private reservaService: ReservaService,
    private usuarioService: UsuarioService,
    private viajesService: ViajesService,
    private router: Router
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarTodasReservas();
      this.cargarViajes();
    }
  }

  listarTodasReservas(): void {
    this.reservaService.obtenerReservas().subscribe({
      next: (data) => {
        this.reservas.set(data);
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al cargar reservas:', err);
        alert('No se pudo cargar la lista de reservas.');
      }
    });
  }

  cargarReservasDelDia(): void {
    this.adminService.obtenerReservasDelDia().subscribe({
      next: (data) => {
        if (typeof data === 'string') {
          this.reservas.set([]);
          alert(data);
        } else {
          this.reservas.set(data);
          alert(`Se encontraron ${data.length} reservas para hoy.`);
        }
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al cargar reservas del día:', err);
        this.reservas.set([]);
        alert('No se pudo cargar las reservas del día.');
      }
    });
  }

  cargarViajes(): void {
    this.viajesService.obtenerViajes().subscribe({
      next: (data) => {
        this.viajesDisponibles = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al cargar viajes:', err);
      }
    });
  }

  irAdministrarViajes(): void {
    this.router.navigate(['/viajes-crud']);
  }

  abrirModalUsuariosPorAutomovil(): void {
    this.idAutomovilBusqueda = 0;
    this.viajesAutomovil = [];
    this.usuariosViaje = [];
    this.mostrarModalUsuariosAutomovil = true;
  }

  cerrarModalUsuariosAutomovil(): void {
    this.mostrarModalUsuariosAutomovil = false;
    this.idAutomovilBusqueda = 0;
    this.viajesAutomovil = [];
    this.usuariosViaje = [];
  }

  buscarViajesPorAutomovil(): void {
    if (!this.idAutomovilBusqueda) {
      alert('Ingrese el ID del automóvil.');
      return;
    }
    this.adminService.obtenerViajesPorAutomovil(this.idAutomovilBusqueda).subscribe({
      next: (data) => {
        if (typeof data === 'string') {
          this.viajesAutomovil = [];
          alert(data);
        } else {
          this.viajesAutomovil = data;
        }
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al buscar viajes:', err);
        alert('No se pudo buscar los viajes.');
      }
    });
  }

  verUsuariosDelViaje(idViaje: number): void {
    this.adminService.obtenerUsuariosPorViaje(idViaje).subscribe({
      next: (data) => {
        if (typeof data === 'string') {
          this.usuariosViaje = [];
          alert(data);
        } else {
          this.usuariosViaje = data;
        }
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al buscar usuarios:', err);
        alert('No se pudo buscar los usuarios.');
      }
    });
  }

  limpiarUsuarios(): void {
    this.usuariosViaje = [];
  }

  abrirModalNuevaReserva(): void {
    this.nuevaReserva = {
      nombre: '',
      apellidos: '',
      cedula: '',
      telefono: '',
      fechaNacimiento: '',
      idViaje: null
    };
    this.mostrarModalReserva = true;
  }

  cerrarModalReserva(): void {
    this.mostrarModalReserva = false;
  }

  realizarReserva(): void {
    const { nombre, apellidos, cedula, telefono, fechaNacimiento, idViaje } = this.nuevaReserva;

    if (!nombre || !apellidos || !cedula || !telefono || !fechaNacimiento) {
      alert('Completa todos los datos personales.');
      return;
    }

    if (!idViaje) {
      alert('Selecciona un viaje.');
      return;
    }

    const usuarioData = {
      nombre: nombre,
      apellidos: apellidos,
      cedula: cedula,
      telefono: telefono,
      fechaNacimiento: fechaNacimiento
    };

    this.usuarioService.guardar(usuarioData).subscribe({
      next: (usuario: any) => {
        const reservaData = {
          idUsuario: usuario.idUsuario,
          idAdministrador: 1,
          idViaje: idViaje
        };
        this.adminService.realizarReservacion(reservaData).subscribe({
          next: (respuesta: any) => {
            alert(respuesta.mensaje || 'Reserva realizada exitosamente');
            this.cerrarModalReserva();
            this.listarTodasReservas();
          },
          error: (err) => {
            console.error('Error al crear reserva:', err);
            alert('Error al crear la reserva');
          }
        });
      },
      error: (err) => {
        console.error('Error al guardar usuario:', err);
        alert('Error al guardar el usuario');
      }
    });
  }

  editarReserva(reserva: any): void {
    this.reservaEditando = JSON.parse(JSON.stringify(reserva));
    this.mostrarModalEditar = true;
  }

  cerrarModalEditar(): void {
    this.mostrarModalEditar = false;
    this.reservaEditando = null;
  }

  actualizarReserva(): void {
    if (!this.reservaEditando) return;

    const reservaActualizar = {
      idUsuario: this.reservaEditando.idUsuario,
      idViaje: this.reservaEditando.idViaje,
      numeroPuesto: this.reservaEditando.numeroPuesto,
      totalPagar: this.reservaEditando.totalPagar,
      estado: this.reservaEditando.estado
    };

    this.reservaService.actualizarReserva(this.reservaEditando.idReserva, reservaActualizar).subscribe({
      next: () => {
        alert('Reserva actualizada correctamente.');
        this.cerrarModalEditar();
        this.listarTodasReservas();
      },
      error: (err) => {
        console.error('Error al actualizar:', err);
        alert('No se pudo actualizar la reserva.');
      }
    });
  }

  registrarPago(idReserva: number): void {
    if (!confirm('¿Registrar pago de esta reserva?')) return;
    this.adminService.registrarPago(idReserva).subscribe({
      next: (respuesta: string) => {
        alert(respuesta || 'Pago registrado correctamente.');
        this.listarTodasReservas();
      },
      error: (err) => {
        console.error('Error al registrar pago:', err);
        alert('No se pudo registrar el pago.');
      }
    });
  }

  cancelarReserva(idReserva: number): void {
    if (!confirm('¿Cancelar esta reserva?')) return;
    this.adminService.cancelarReservacion(idReserva).subscribe({
      next: (respuesta: string) => {
        alert(respuesta || 'Reserva cancelada correctamente.');
        this.listarTodasReservas();
      },
      error: (err) => {
        console.error('Error al cancelar:', err);
        alert('No se pudo cancelar la reserva.');
      }
    });
  }

  eliminarReserva(idReserva: number): void {
    if (!confirm('¿Eliminar esta reserva?')) return;
    this.reservaService.eliminarReserva(idReserva).subscribe({
      next: () => {
        alert('Reserva eliminada correctamente.');
        this.listarTodasReservas();
      },
      error: (err) => {
        console.error('Error al eliminar:', err);
        alert('No se pudo eliminar la reserva.');
      }
    });
  }

  irAdministrarAutomoviles(): void {
    this.router.navigate(['/administrar-automoviles']);
  }

  irAdministrarDestinos(): void {
    this.router.navigate(['/administrar-destinos']);
  }
}