import {
  Component,
  OnInit,
  inject,
  PLATFORM_ID,
  ChangeDetectorRef,
  signal
} from '@angular/core';

import {
  CommonModule,
  isPlatformBrowser
} from '@angular/common';

import { FormsModule } from '@angular/forms';

import { Reserva } from '../entidades/reserva';
import { ReservaService } from '../servicios/reserva';

@Component({
  selector: 'app-reserva',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './reserva.html',
  styleUrls: ['./reserva.css'],
})
export class ReservaComponent implements OnInit {

  reservas = signal<Reserva[]>([]);

  reserva: any = new Reserva();

  estadoBusqueda: string = '';

  fechaBusqueda: string = '';

  private detector = inject(PLATFORM_ID);

  private cdr = inject(ChangeDetectorRef);

  constructor(
    private servicioReserva: ReservaService
  ) {}

  ngOnInit(): void {

    if (isPlatformBrowser(this.detector)) {

      this.listarReservas();

    }

  }

  listarReservas() {

    this.servicioReserva
      .obtenerReservas()
      .subscribe(dato => {

        this.reservas.set(dato);

        console.log(dato);

        this.cdr.detectChanges();

      });

  }

  buscarReserva() {

    if (!this.reserva.idReserva) {

      alert('Ingrese el ID de la reserva');

      return;

    }

    this.servicioReserva
      .buscarReserva(this.reserva.idReserva)
      .subscribe(dato => {

        if (typeof dato === 'string') {

          alert(dato);

          return;

        }

        this.reservas.set([dato]);

        this.cdr.detectChanges();

      });

  }

  consultarReserva() {

    if (!this.reserva.idReserva) {

      alert('Ingrese el ID de la reserva');

      return;

    }

    this.servicioReserva
      .consultarReserva(this.reserva.idReserva)
      .subscribe(dato => {

        if (typeof dato === 'string') {

          alert(dato);

          return;

        }

        this.reservas.set([dato]);

        this.cdr.detectChanges();

      });

  }

  buscarPorEstado() {

    if (this.estadoBusqueda.trim() === '') {

      alert('Ingrese un estado');

      return;

    }

    this.servicioReserva
      .buscarPorEstado(this.estadoBusqueda)
      .subscribe(dato => {

        if (typeof dato === 'string') {

          alert(dato);

          return;

        }

        this.reservas.set(dato);

        this.cdr.detectChanges();

      });

  }

  buscarPorFecha() {

    if (this.fechaBusqueda === '') {

      alert('Seleccione una fecha');

      return;

    }

    this.servicioReserva
      .buscarPorFecha(this.fechaBusqueda)
      .subscribe(dato => {

        if (typeof dato === 'string') {

          alert(dato);

          return;

        }

        this.reservas.set(dato);

        this.cdr.detectChanges();

      });

  }

  cancelarReserva() {

    if (!this.reserva.idReserva) {

      alert('Ingrese el ID de la reserva');

      return;

    }

    this.servicioReserva
      .cancelarReserva(this.reserva.idReserva)
      .subscribe(dato => {

        alert(dato);

        this.listarReservas();

      });

  }

  eliminarReserva(idReserva: number) {

    if (!confirm('¿Desea eliminar la reserva?')) {

      return;

    }

    this.servicioReserva
      .eliminarReserva(idReserva)
      .subscribe(dato => {

        console.log(dato);

        this.listarReservas();

      });

  }

}