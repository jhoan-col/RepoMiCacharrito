import { Component, OnInit, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Automovil } from '../entidades/automovil';
import { AutomovilService } from '../servicios/automovil';

@Component({
    selector: 'app-automovil',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterLink],
    templateUrl: './automovil.html',
    styleUrls: ['./automovil.css'],
})
export class AutomovilComponent implements OnInit {
    automoviles: Automovil[] = [];
    loading = false;

    showModal = false;
    editing: Automovil | null = null;
    form: { numeroAutomovil: string; capacidad: number } = {
        numeroAutomovil: '',
        capacidad: 4,
    };

    private automovilService = inject(AutomovilService);
    private cdr = inject(ChangeDetectorRef);

    ngOnInit(): void {
        this.cargarAutomoviles();
    }

    cargarAutomoviles(): void {
        this.loading = true;
        this.automovilService.listarTodo().subscribe({
            next: (data) => {
                this.automoviles = [...data];
                this.loading = false;
                this.cdr.detectChanges();
            },
            error: (err) => {
                console.error('Error al cargar automóviles:', err);
                this.loading = false;
                alert('No se pudo cargar la lista de automóviles.');
            },
        });
    }

    openAdd(): void {
        this.editing = null;
        this.form = { numeroAutomovil: '', capacidad: 4 };
        this.showModal = true;
    }

    openEdit(a: Automovil): void {
        this.editing = { ...a };
        this.form = {
            numeroAutomovil: a.numeroAutomovil,
            capacidad: a.capacidad,
        };
        this.showModal = true;
    }

    save(): void {
        const numeroAutomovil = this.form.numeroAutomovil.trim();
        const capacidad = Number(this.form.capacidad);

        if (!numeroAutomovil || capacidad <= 0) {
            alert('Completa número de automóvil y capacidad válida.');
            return;
        }

        const payload: Automovil = {
            idAutomovil: this.editing ? this.editing.idAutomovil : 0,
            numeroAutomovil,
            capacidad,
        };

        if (this.editing) {
            this.automovilService.actualizar(this.editing.idAutomovil, payload).subscribe({
                next: () => {
                    this.cargarAutomoviles();
                    this.closeModal();
                },
                error: (err) => {
                    console.error('Error al actualizar:', err);
                    alert('No se pudo actualizar el automóvil.');
                },
            });
        } else {
            this.automovilService.guardar(payload).subscribe({
                next: () => {
                    this.cargarAutomoviles();
                    this.closeModal();
                },
                error: (err) => {
                    console.error('Error al guardar:', err);
                    alert('No se pudo guardar el automóvil.');
                },
            });
        }
    }

    delete(idAutomovil: number): void {
        if (!confirm('¿Eliminar este automóvil?')) return;

        this.automovilService.eliminar(idAutomovil).subscribe({
            next: (respuesta: string) => {
                if (respuesta.includes('viajes') || respuesta.includes('programados')) {
                    alert('No se puede eliminar el automóvil porque tiene uno o más viajes programados.');
                } else {
                    alert('Automóvil eliminado correctamente.');
                    this.cargarAutomoviles();
                }
            },
            error: (err) => {
                console.error('Error al eliminar:', err);
                if (err.status === 400) {
                    alert('No se puede eliminar el automóvil porque tiene uno o más viajes programados.');
                } else if (err.status === 404) {
                    alert('El automóvil no existe.');
                } else if (err.error && typeof err.error === 'string') {
                    alert(err.error);
                } else {
                    alert('Error al eliminar el automóvil.');
                }
            },
        });
    }

    closeModal(): void {
        this.showModal = false;
        this.editing = null;
        this.form = { numeroAutomovil: '', capacidad: 4 };
    }
}