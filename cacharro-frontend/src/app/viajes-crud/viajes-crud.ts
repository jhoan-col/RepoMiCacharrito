import { Component, OnInit, signal, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ViajesService } from '../servicios/viajes';
import { AutomovilService } from '../servicios/automovil';
import { DestinoService } from '../servicios/destino';
import { Viajes } from '../entidades/viajes';

@Component({
  selector: 'app-viajes-crud',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './viajes-crud.html',
  styleUrls: ['./viajes-crud.css'],
})
export class ViajesCrudComponent implements OnInit {
  viajes = signal<Viajes[]>([]);
  automoviles: any[] = [];
  destinos: any[] = [];

  mostrarModal = false;
  modoEdicion = false;
  viajeSeleccionado: any = {
    idViaje: 0,
    idAutomovil: null,
    idDestino: null,
    fecha: '',
    horaSalida: '',
    puestosDisponibles: 1
  };

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(
    private viajesService: ViajesService,
    private automovilService: AutomovilService,
    private destinoService: DestinoService
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarViajes();
      this.cargarAutomoviles();
      this.cargarDestinos();
    }
  }

  listarViajes(): void {
    this.viajesService.obtenerViajes().subscribe({
      next: (data) => {
        this.viajes.set(data);
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al cargar viajes:', err);
        alert('No se pudo cargar la lista de viajes.');
      }
    });
  }

  cargarAutomoviles(): void {
    this.automovilService.listarTodo().subscribe({
      next: (data) => {
        this.automoviles = data;
        this.cdr.detectChanges();
      },
      error: (err) => console.error('Error al cargar automóviles:', err)
    });
  }

  cargarDestinos(): void {
    this.destinoService.obtenerDestinos().subscribe({
      next: (data) => {
        this.destinos = data;
        this.cdr.detectChanges();
      },
      error: (err) => console.error('Error al cargar destinos:', err)
    });
  }

  abrirModalNuevo(): void {
    this.modoEdicion = false;
    this.viajeSeleccionado = {
      idViaje: 0,
      idAutomovil: null,
      idDestino: null,
      fecha: '',
      horaSalida: '',
      puestosDisponibles: 1
    };
    this.mostrarModal = true;
  }

  editarViaje(viaje: any): void {
    this.modoEdicion = true;
    this.viajeSeleccionado = {
      idViaje: viaje.idViaje,
      idAutomovil: viaje.idAutomovil?.idAutomovil,
      idDestino: viaje.idDestino?.idDestino,
      fecha: viaje.fecha,
      horaSalida: viaje.horaSalida,
      puestosDisponibles: viaje.puestosDisponibles || 1
    };
    this.mostrarModal = true;
  }

  guardarViaje(): void {
    const idAutomovil = this.viajeSeleccionado.idAutomovil;
    const idDestino = this.viajeSeleccionado.idDestino;
    const fecha = this.viajeSeleccionado.fecha;
    const horaSalida = this.viajeSeleccionado.horaSalida;
    const puestosDisponibles = this.viajeSeleccionado.puestosDisponibles;

    console.log('Valores a enviar:');
    console.log('idAutomovil:', idAutomovil);
    console.log('idDestino:', idDestino);
    console.log('fecha:', fecha);
    console.log('horaSalida:', horaSalida);
    console.log('puestosDisponibles:', puestosDisponibles);

    if (!idAutomovil) {
      alert('Selecciona un automóvil.');
      return;
    }
    if (!idDestino) {
      alert('Selecciona un destino.');
      return;
    }
    if (!fecha) {
      alert('Selecciona una fecha.');
      return;
    }
    if (!horaSalida) {
      alert('Ingresa una hora de salida.');
      return;
    }
    if (!puestosDisponibles || puestosDisponibles <= 0) {
      alert('Ingresa una cantidad válida de puestos disponibles.');
      return;
    }

    const viajeData = {
      idAutomovil: Number(idAutomovil),
      idDestino: Number(idDestino),
      fecha: fecha,
      horaSalida: horaSalida,
      puestosDisponibles: Number(puestosDisponibles)
    };

    console.log('Datos a enviar (formato simplificado):', JSON.stringify(viajeData, null, 2));

    if (this.modoEdicion) {
      this.viajesService.actualizarViaje(this.viajeSeleccionado.idViaje, viajeData).subscribe({
        next: (response) => {
          console.log('Respuesta exitosa:', response);
          alert('Viaje actualizado correctamente.');
          this.cerrarModal();
          this.listarViajes();
        },
        error: (err) => {
          console.error('Error completo:', err);
          if (err.error && typeof err.error === 'string') {
            alert(err.error);
          } else if (err.error && err.error.message) {
            alert(err.error.message);
          } else {
            alert('No se pudo actualizar el viaje.');
          }
        }
      });
    } else {
      this.viajesService.guardarViaje(viajeData).subscribe({
        next: (response) => {
          console.log('Respuesta exitosa:', response);
          alert('Viaje guardado correctamente.');
          this.cerrarModal();
          this.listarViajes();
        },
        error: (err) => {
          console.error('Error completo:', err);
          if (err.error && typeof err.error === 'string') {
            alert(err.error);
          } else if (err.error && err.error.message) {
            alert(err.error.message);
          } else {
            alert('No se pudo guardar el viaje.');
          }
        }
      });
    }
  }

  eliminarViaje(idViaje: number): void {
    if (!confirm('¿Eliminar este viaje?')) return;

    this.viajesService.eliminarViaje(idViaje).subscribe({
      next: (respuesta: string) => {
        if (respuesta && respuesta.includes('reservas')) {
          alert(respuesta);
        } else {
          alert('Viaje eliminado correctamente.');
          this.listarViajes();
        }
      },
      error: (err) => {
        console.error('Error al eliminar:', err);
        if (err.error && typeof err.error === 'string') {
          alert(err.error);
        } else {
          alert('No se pudo eliminar el viaje.');
        }
      }
    });
  }

  cerrarModal(): void {
    this.mostrarModal = false;
    this.viajeSeleccionado = null;
  }
}