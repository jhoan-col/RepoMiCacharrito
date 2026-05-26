import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ReservaService } from '../../servicios/reserva';
import { Usuario } from '../../entidades/usuario';

@Component({
    selector: 'app-usuarios-automovil',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterLink],
    templateUrl: './usuarios-automovil.html',
    styleUrls: ['./usuarios-automovil.css']
})
export class UsuariosAutomovilComponent {
    idAutomovil = '';
    buscar = false;
    viajes: any[] = [];
    usuarios: Usuario[] = [];
    viajeSeleccionado: any = null;

    constructor(private reservaService: ReservaService) {}

    buscarViajes(): void {
        const id = Number(this.idAutomovil.trim());
        if (!id) {
            this.viajes = [];
            this.buscar = true;
            return;
        }
        this.reservaService.obtenerViajesPorAutomovil(id).subscribe({
            next: (viajes: any[]) => {
                this.viajes = viajes;
                this.buscar = true;
                this.viajeSeleccionado = null;
                this.usuarios = [];
            },
            error: () => {
                this.viajes = [];
                this.buscar = true;
                alert('No se pudo obtener la lista de viajes para ese automóvil.');
            }
        });
    }

    verUsuarios(viaje: any): void {
        this.viajeSeleccionado = viaje;
        this.reservaService.obtenerUsuariosPorViaje(viaje.idViaje).subscribe({
            next: (usuarios: Usuario[]) => {
                this.usuarios = usuarios;
            },
            error: () => {
                this.usuarios = [];
                alert('No se pudo obtener la lista de usuarios para ese viaje.');
            }
        });
    }

    cerrarUsuarios(): void {
        this.viajeSeleccionado = null;
        this.usuarios = [];
    }

    limpiarBusqueda(): void {
        this.idAutomovil = '';
        this.viajes = [];
        this.usuarios = [];
        this.buscar = false;
        this.viajeSeleccionado = null;
    }
}