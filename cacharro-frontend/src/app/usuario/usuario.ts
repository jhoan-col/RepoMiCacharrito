import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Reserva } from '../entidades/reserva';
import { ReservaService } from '../servicios/reserva';
import { UsuarioService } from '../servicios/usuario'; // Necesitaremos el servicio de usuario para actualizarlo

declare var bootstrap: any;

@Component({
  selector: 'app-usuario',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuario.html',
  styleUrls: ['./usuario.css']
})
export class UsuarioComponent {
  cedulaBusqueda: string = '';
  reservasUsuario = signal<Reserva[]>([]);
  busquedaRealizada = false;
  
  reservaSeleccionada: any = { usuario: {} };
  private modalInstancia: any;

  private reservaService = inject(ReservaService);
  private usuarioService = inject(UsuarioService);

  buscarViajes() {
    if (!this.cedulaBusqueda.trim()) {
      alert('Por favor, ingresa tu número de cédula.');
      return;
    }
    this.reservaService.buscarPorCedula(this.cedulaBusqueda).subscribe(data => {
      this.reservasUsuario.set(data);
      this.busquedaRealizada = true;
    });
  }

  cancelarReserva(idReserva: number) {
    if (!confirm('¿Estás seguro de que deseas cancelar esta reserva? Esta acción no se puede deshacer.')) {
      return;
    }
    this.reservaService.cancelarReserva(idReserva).subscribe(() => {
      alert('Tu reserva ha sido cancelada.');
      this.buscarViajes(); // Recargamos la lista de viajes
    });
  }

  abrirModalEditar(reserva: Reserva) {
    // Clonamos el objeto para no modificar la tabla directamente
    this.reservaSeleccionada = {
      ...reserva,
      usuario: { ...reserva.idUsuario }
    };
    this.obtenerModal().show();
  }

  guardarCambios() {
    const usuarioActualizado = this.reservaSeleccionada.usuario;
    this.usuarioService.actualizarUsuario(usuarioActualizado.idUsuario, usuarioActualizado).subscribe(() => {
      alert('Tus datos han sido actualizados con éxito.');
      this.obtenerModal().hide();
      this.buscarViajes(); // Recargamos para ver los datos frescos
    });
  }

  private obtenerModal() {
    if (!this.modalInstancia) {
      this.modalInstancia = new bootstrap.Modal(document.getElementById('usuarioEditaReservaModal'));
    }
    return this.modalInstancia;
  }
}