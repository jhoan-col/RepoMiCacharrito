import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef, signal } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Reserva } from '../entidades/reserva';
import { ReservaService } from '../servicios/reserva';

@Component({
    selector: 'app-reserva',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterLink],
    templateUrl: './reserva.html',
    styleUrls: ['./reserva.css'],
})
export class ReservaComponent implements OnInit {
    reservas = signal<Reserva[]>([]);
    mostrarModal = false;
    modoEdicion = false;
    reservaSeleccionada: any = {
        idReserva: 0,
        idUsuario: null,
        idViaje: null,
        numeroPuesto: null,
        totalPagar: null,
        estado: 'Reservada'
    };

    private detector = inject(PLATFORM_ID);
    private cdr = inject(ChangeDetectorRef);

    constructor(private reservaService: ReservaService) {}

    ngOnInit(): void {
        if (isPlatformBrowser(this.detector)) {
            this.listarReservas();
        }
    }

    listarReservas(): void {
        this.reservaService.obtenerReservas().subscribe({
            next: (data) => {
                console.log('Reservas cargadas:', data);
                this.reservas.set(data);
                this.cdr.detectChanges();
            },
            error: (err) => {
                console.error('Error al cargar reservas:', err);
                alert('No se pudo cargar la lista de reservas.');
            }
        });
    }

    abrirNuevaReserva(): void {
        this.modoEdicion = false;
        this.reservaSeleccionada = {
            idReserva: 0,
            idUsuario: null,
            idViaje: null,
            numeroPuesto: null,
            totalPagar: null,
            estado: 'Reservada'
        };
        this.mostrarModal = true;
    }

    editarReserva(reserva: any): void {
        console.log('Editar reserva:', reserva);
        this.modoEdicion = true;
        this.reservaSeleccionada = {
            idReserva: reserva.idReserva,
            idUsuario: reserva.idUsuario?.idUsuario,
            idViaje: reserva.idViaje?.idViaje,
            numeroPuesto: reserva.numeroPuesto,
            totalPagar: reserva.totalPagar,
            estado: reserva.estado
        };
        this.mostrarModal = true;
    }

    guardarReserva(): void {
        const idUsuario = this.reservaSeleccionada.idUsuario;
        const idViaje = this.reservaSeleccionada.idViaje;
        const numeroPuesto = this.reservaSeleccionada.numeroPuesto;
        const totalPagar = this.reservaSeleccionada.totalPagar;

        if (!idUsuario || !idViaje || !numeroPuesto || !totalPagar) {
            alert('Completa todos los campos.');
            return;
        }

        if (this.modoEdicion) {
            const reservaActualizar = {
                idUsuario: { idUsuario: idUsuario },
                idViaje: { idViaje: idViaje },
                numeroPuesto: numeroPuesto,
                totalPagar: totalPagar,
                estado: this.reservaSeleccionada.estado
            };
            this.reservaService.actualizarReserva(this.reservaSeleccionada.idReserva, reservaActualizar).subscribe({
                next: () => {
                    alert('Reserva actualizada correctamente.');
                    this.cerrarModal();
                    this.listarReservas();
                },
                error: (err) => {
                    console.error('Error al actualizar:', err);
                    alert('No se pudo actualizar la reserva.');
                }
            });
        } else {
            const nuevaReserva = {
                idUsuario: { idUsuario: idUsuario },
                idViaje: { idViaje: idViaje },
                numeroPuesto: numeroPuesto,
                totalPagar: totalPagar,
                estado: 'Reservada',
                fechaReserva: new Date().toISOString().split('T')[0]
            };
            this.reservaService.crearReserva(nuevaReserva).subscribe({
                next: () => {
                    alert('Reserva creada correctamente.');
                    this.cerrarModal();
                    this.listarReservas();
                },
                error: (err) => {
                    console.error('Error al crear:', err);
                    alert('No se pudo crear la reserva.');
                }
            });
        }
    }

    registrarPago(idReserva: number): void {
        console.log('registrarPago llamado con id:', idReserva);
        if (!confirm('¿Registrar pago de esta reserva?')) return;
        this.reservaService.registrarPago(idReserva).subscribe({
            next: (respuesta: string) => {
                alert(respuesta || 'Pago registrado correctamente.');
                this.listarReservas();
            },
            error: (err) => {
                console.error('Error al registrar pago:', err);
                alert('No se pudo registrar el pago.');
            }
        });
    }

    cancelarReserva(idReserva: number): void {
        console.log('cancelarReserva llamado con id:', idReserva);
        if (!confirm('¿Cancelar esta reserva?')) return;
        this.reservaService.cancelarReserva(idReserva).subscribe({
            next: (respuesta: string) => {
                alert(respuesta || 'Reserva cancelada correctamente.');
                this.listarReservas();
            },
            error: (err) => {
                console.error('Error al cancelar:', err);
                alert('No se pudo cancelar la reserva.');
            }
        });
    }

    eliminarReserva(idReserva: number): void {
        console.log('eliminarReserva llamado con id:', idReserva);
        if (!confirm('¿Eliminar esta reserva? Esta acción no se puede deshacer.')) return;
        this.reservaService.eliminarReserva(idReserva).subscribe({
            next: (respuesta: string) => {
                alert(respuesta || 'Reserva eliminada correctamente.');
                this.listarReservas();
            },
            error: (err) => {
                console.error('Error al eliminar:', err);
                alert('No se pudo eliminar la reserva.');
            }
        });
    }

    cerrarModal(): void {
        this.mostrarModal = false;
        this.reservaSeleccionada = {
            idReserva: 0,
            idUsuario: null,
            idViaje: null,
            numeroPuesto: null,
            totalPagar: null,
            estado: 'Reservada'
        };
    }
}