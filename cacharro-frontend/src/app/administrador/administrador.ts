<<<<<<< HEAD
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Component, ChangeDetectorRef, computed, inject, OnInit, PLATFORM_ID, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Administrador } from '../entidades/administradores';
// NOTA: Necesitarás crear y/o importar estos modelos
// import { Reserva } from '../entidades/reserva'; 
// import { Usuario } from '../entidades/usuario';
// import { Viaje } from '../entidades/viaje';
=======
import { CommonModule, Location } from '@angular/common';
import { Component, ChangeDetectorRef, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
>>>>>>> Sebastian
import { AdministradorService } from '../servicios/administrador';

@Component({
  selector: 'app-administrador',
<<<<<<< HEAD
  standalone: true, // Asegúrate de que sea standalone si no usas módulos
  imports: [CommonModule, FormsModule],
  templateUrl: './administrador.html',
  styleUrl: './administrador.css',
})
export class AdministradorComponent implements OnInit {
  
  // Señal para almacenar las reservas del día
  reservasDelDia = signal<any[]>([]); // Deberías usar tu modelo 'Reserva[]'

  constructor(
    private adminService: AdministradorService, 
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    // Puedes llamar a listarReservasDelDia() aquí si quieres que se carguen al inicio
  }

  // --- MÉTODOS REQUERIDOS POR EL HTML ---

  listarReservasDelDia(): void {
    console.log('Función para listar reservas del día...');
    // Lógica para llamar al servicio que trae las reservas
    // this.adminService.getReservasHoy().subscribe(data => {
    //   this.reservasDelDia.set(data);
    // });
  }

  abrirModalNuevaReserva(): void {
    console.log('Abriendo modal para nueva reserva...');
    // Lógica para mostrar un modal de creación
=======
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
>>>>>>> Sebastian
  }

  abrirModalBusqueda(): void {
    console.log('Abriendo modal para buscar usuarios por auto...');
<<<<<<< HEAD
    // Lógica para mostrar un modal de búsqueda
=======
>>>>>>> Sebastian
  }

  registrarPago(idReserva: number): void {
    console.log(`Registrando pago para la reserva ID: ${idReserva}`);
<<<<<<< HEAD
    // Lógica para llamar al servicio de pago
=======
>>>>>>> Sebastian
  }

  abrirModalModificar(reserva: any): void {
    console.log('Abriendo modal para modificar la reserva:', reserva);
<<<<<<< HEAD
    // Lógica para mostrar un modal de edición con los datos de la reserva
=======
>>>>>>> Sebastian
  }

  cancelarReserva(idReserva: number): void {
    console.log(`Cancelando la reserva ID: ${idReserva}`);
<<<<<<< HEAD
    // Lógica para llamar al servicio de cancelación
=======
>>>>>>> Sebastian
  }
}