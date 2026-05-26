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

import { Destino } from '../entidades/destino';
import { DestinoService } from '../servicios/destino';

@Component({
  selector: 'app-destino',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './destino.html',
  styleUrls: ['./destino.css'],
})
export class DestinoComponent implements OnInit {

  destinos = signal<Destino[]>([]);

  destino: Destino = new Destino();

  tarifaEncontrada: number = 0;

  idBusquedaTarifa: string = '';

  private detector = inject(PLATFORM_ID);

  private cdr = inject(ChangeDetectorRef);

  constructor(private servicioDestino: DestinoService) { }

  ngOnInit(): void {

    if (isPlatformBrowser(this.detector)) {

      this.listarDestinos();

    }

  }

  listarDestinos() {

    this.servicioDestino.obtenerDestinos()
      .subscribe(dato => {

        this.destinos.set(dato);

        console.log(dato);

        this.cdr.detectChanges();

      });

  }

  guardarDestino() {

    this.servicioDestino
      .guardarDestino(this.destino)
      .subscribe(dato => {

        console.log(dato);

        this.destino = new Destino();

        this.listarDestinos();

      });

  }

  buscarDestino() {

    if (this.destino.idDestino === '') {

      alert('Ingrese el ID del destino');

      return;

    }

    this.servicioDestino
      .buscarDestino(this.destino.idDestino)
      .subscribe(dato => {

        this.destino = dato;

        console.log(dato);

        this.cdr.detectChanges();

      });

  }

  eliminarDestino() {

    if (this.destino.idDestino === '') {

      alert('Ingrese el ID del destino');

      return;

    }

    this.servicioDestino
      .eliminarDestino(this.destino.idDestino)
      .subscribe(dato => {

        console.log(dato);

        this.destino = new Destino();

        this.listarDestinos();

      });

  }

  buscarTarifa() {

    if (this.idBusquedaTarifa === '') {

      alert('Ingrese el ID del destino');

      return;

    }

    this.servicioDestino
      .buscarTarifa(this.idBusquedaTarifa)
      .subscribe(dato => {

        this.tarifaEncontrada = Number(dato);

        console.log(dato);

        this.cdr.detectChanges();

      });

  }

}