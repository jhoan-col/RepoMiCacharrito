import {
  Component,
  OnInit,
  inject,
  PLATFORM_ID,
  ChangeDetectorRef,
  signal
} from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Destino } from '../entidades/destino';
import { DestinoService } from '../servicios/destino';

@Component({
  selector: 'app-destino',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './destino.html',
  styleUrls: ['./destino.css'],
})
export class DestinoComponent implements OnInit {
  destinos = signal<Destino[]>([]);
  destino: Destino = new Destino();

  mostrarFormulario = false;
  modoEdicion = false;

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(private servicioDestino: DestinoService) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarDestinos();
    }
  }

  listarDestinos(): void {
    this.servicioDestino.obtenerDestinos().subscribe({
      next: (dato) => {
        this.destinos.set(dato);
        this.cdr.detectChanges();
      },
      error: () => alert('No se pudo cargar la lista de destinos.'),
    });
  }

  abrirNuevo(): void {
    this.modoEdicion = false;
    this.destino = new Destino();
    this.mostrarFormulario = true;
  }

  editarDestino(destino: Destino): void {
    this.modoEdicion = true;
    this.destino = { ...destino };
    this.mostrarFormulario = true;
  }

  guardar(): void {
    const idDestino = String(this.destino.idDestino || '').trim();
    const nombreDestino = String(this.destino.nombreDestino || '').trim();
    const tarifaDestino = Number(this.destino.tarifaDestino);

    if (!idDestino || !nombreDestino || tarifaDestino <= 0) {
      alert('Completa ID, nombre y tarifa válida.');
      return;
    }

    if (this.modoEdicion) {
      this.servicioDestino.actualizarDestino(idDestino, this.destino).subscribe({
        next: () => {
          this.cerrarFormulario();
          this.listarDestinos();
        },
        error: () => alert('No se pudo actualizar el destino.'),
      });
    } else {
      this.servicioDestino.guardarDestino(this.destino).subscribe({
        next: () => {
          this.cerrarFormulario();
          this.listarDestinos();
        },
        error: () => alert('No se pudo guardar el destino.'),
      });
    }
  }

  eliminarDestino(idDestino: string): void {
    if (!confirm('¿Deseas eliminar este destino?')) return;

    this.servicioDestino.eliminarDestino(idDestino).subscribe({
      next: () => this.listarDestinos(),
      error: () => alert('No se pudo eliminar el destino.'),
    });
  }

  cerrarFormulario(): void {
    this.mostrarFormulario = false;
    this.modoEdicion = false;
    this.destino = new Destino();
  }
}