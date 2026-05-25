import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef, signal, computed } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Viajes } from '../entidades/viajes';
import { ViajesService } from '../servicios/viajes';

@Component({
  selector: 'app-viajes',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './viajes.html',
  styleUrls: ['./viajes.css'],
})
export class ViajesComponent implements OnInit {
  viajes = signal<Viajes[]>([]);
  viaje: any = new Viajes();
  tipo: number = 1;
  filtroDestino: string = '';
  filtroFecha: string = '';

  private detector = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  constructor(private servicioViajes: ViajesService) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.detector)) {
      this.listarV();
    }
  }

  private listarV() {
    this.servicioViajes.obtenerViajes().subscribe(dato => {
      this.viajes.set(dato);
      console.log(dato);
      this.cdr.detectChanges();
    });
    console.log(this.viajes);
  }

  paginaActual = signal(1);
  itemsPorPagina = 3;

  datosPaginados = computed(() => {
    const inicio = (this.paginaActual() - 1) * this.itemsPorPagina;
    const fin = inicio + this.itemsPorPagina;
    return this.viajes().slice(inicio, fin);
  });

  totalPaginas = computed(() =>
    Math.ceil(this.viajes().length / this.itemsPorPagina)
  );

  cambiarPagina(nuevaPagina: number) {
    if (nuevaPagina >= 1 && nuevaPagina <= this.totalPaginas()) {
      this.paginaActual.set(nuevaPagina);
    }
  }

  abrirModal() {
    const modal = document.getElementById('registro');
    if (modal != null) modal.style.display = 'block';
  }

  cerrarModal() {
    this.viaje = new Viajes();
    const modal = document.getElementById('registro');
    if (modal != null) modal.style.display = 'none';
    this.tipo = 1;
  }

  guardarV() {
    for (let v in this.viaje) {
      if (this.viaje[v] == null) {
        alert('ups, faltan datos');
        return;
      } else {
        this.servicioViajes.guardarViaje(this.viaje).subscribe(dato => {
          console.log(dato);
          this.cerrarModal();
          this.listarV();
        });
      }
    }
  }

  actualizarV(v: Viajes) {
    this.tipo = 0;
    this.viaje = v;
    this.abrirModal();
  }

  eliminarV(idViaje: number) {
    this.servicioViajes.eliminarViaje(idViaje).subscribe(dato => {
      console.log(dato);
      this.listarV();
    });
  }

  buscarV() {
    const idViaje = Number((document.getElementById('idViaje') as HTMLInputElement).value);
    this.servicioViajes.buscarViaje(idViaje).subscribe(dato => {
      this.viaje = dato;
      this.tipo = 2;
      this.abrirModal();
      this.cdr.detectChanges();
    });
  }
}