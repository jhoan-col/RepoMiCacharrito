import { CommonModule, Location } from '@angular/common';
import { Component, ChangeDetectorRef, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AdministradorService } from '../servicios/administrador';

@Component({
  selector: 'app-administrador',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './administrador.html',
  styleUrls: ['./administrador.css'],
})
export class AdministradorComponent implements OnInit {
  reservasDelDia = signal<any[]>([]);

  constructor(
    private adminService: AdministradorService,
    private cdr: ChangeDetectorRef,
    private location: Location,
    private router: Router
  ) {}

  ngOnInit(): void {}

  volver(): void {
    this.location.back();
  }

  irAdministrarDestinos(): void {
    this.router.navigate(['/administrar-destinos']);
  }

  irAdministrarAutomoviles(): void {
    this.router.navigate(['/administrar-automoviles']);
  }

  abrirModalNuevaReserva(): void {
    // Mantengo el método para compatibilidad: navega a la vista de reservas
    this.router.navigate(['/reservas']);
  }

  listarReservasDelDia(): void {
    console.log('Función para listar reservas del día...');
  }

  abrirModalBusqueda(): void {
    console.log('Abriendo modal para buscar usuarios por auto...');
  }

  registrarPago(idReserva: number): void {
    console.log(`Registrando pago para la reserva ID: ${idReserva}`);
  }

  abrirModalModificar(reserva: any): void {
    console.log('Abriendo modal para modificar la reserva:', reserva);
  }

  cancelarReserva(idReserva: number): void {
    console.log(`Cancelando la reserva ID: ${idReserva}`);
  }
}