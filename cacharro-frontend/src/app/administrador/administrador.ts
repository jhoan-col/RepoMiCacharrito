import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Component, ChangeDetectorRef, computed, inject, OnInit, PLATFORM_ID, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Administrador } from '../entidades/administradores';
// NOTA: Necesitarás crear y/o importar estos modelos
// import { Reserva } from '../entidades/reserva'; 
// import { Usuario } from '../entidades/usuario';
// import { Viaje } from '../entidades/viaje';
import { AdministradorService } from '../servicios/administrador';

@Component({
  selector: 'app-administrador',
  standalone: true, // Asegúrate de que sea standalone si no usas módulos
  imports: [CommonModule, FormsModule],
  templateUrl: './administrador.html',
  styleUrls: ['./administrador.css'],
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
  }

  abrirModalBusqueda(): void {
    console.log('Abriendo modal para buscar usuarios por auto...');
    // Lógica para mostrar un modal de búsqueda
  }

  registrarPago(idReserva: number): void {
    console.log(`Registrando pago para la reserva ID: ${idReserva}`);
    // Lógica para llamar al servicio de pago
  }

  abrirModalModificar(reserva: any): void {
    console.log('Abriendo modal para modificar la reserva:', reserva);
    // Lógica para mostrar un modal de edición con los datos de la reserva
  }

  cancelarReserva(idReserva: number): void {
    console.log(`Cancelando la reserva ID: ${idReserva}`);
    // Lógica para llamar al servicio de cancelación
  }
}