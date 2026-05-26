import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UsuarioService } from '../servicios/usuario';

@Component({
  selector: 'app-usuario',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuario.html',
  styleUrls: ['./usuario.css']
})
export class UsuarioComponent {
  cedulaBusqueda = '';
  reservasUsuario = signal<any[]>([]);
  busquedaRealizada = false;
  mensajeError = '';

  private usuarioService = inject(UsuarioService);

  buscarViajes() {
    if (!this.cedulaBusqueda.trim()) {
      alert('Por favor, ingresa tu número de cédula.');
      return;
    }

    this.mensajeError = '';
    this.busquedaRealizada = false;

    this.usuarioService.buscarPorCedula(this.cedulaBusqueda.trim()).subscribe({
      next: (usuario: any) => {
        if (typeof usuario === 'string') {
          this.mensajeError = 'No se encontró ningún usuario con esa cédula.';
          this.reservasUsuario.set([]);
          this.busquedaRealizada = true;
          return;
        }

        this.usuarioService.consultarReservas(usuario.idUsuario).subscribe({
          next: (reservas: any) => {
            if (typeof reservas === 'string') {
              this.reservasUsuario.set([]);
            } else {
              this.reservasUsuario.set(reservas);
            }
            this.busquedaRealizada = true;
          },
          error: () => {
            this.mensajeError = 'Error al consultar las reservas.';
            this.busquedaRealizada = true;
          }
        });
      },
      error: () => {
        this.mensajeError = 'Error al buscar el usuario.';
        this.busquedaRealizada = true;
      }
    });
  }

  cancelarReserva(idReserva: number, idUsuario: number) {
    if (!confirm('¿Estás seguro de que deseas cancelar esta reserva?')) return;

    this.usuarioService.cancelarReserva(idReserva, idUsuario).subscribe({
      next: () => {
        alert('Reserva cancelada correctamente.');
        this.buscarViajes();
      },
      error: () => alert('No se pudo cancelar la reserva.')
    });
  }
} 