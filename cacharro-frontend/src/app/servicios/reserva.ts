import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Reserva } from '../entidades/reserva';

@Injectable({
  providedIn: 'root',
})
export class ReservaService {

  constructor(private httpClient: HttpClient) { }

  private listaR = 'http://localhost:8080/reserva/r/listarTodo/';
  private eliminarR = 'http://localhost:8080/reserva/r/eliminarReserva/';
  private buscarIdR = 'http://localhost:8080/reserva/r/buscarId/';
  private buscarEstadoR = 'http://localhost:8080/reserva/r/buscarEstado/';
  private buscarFechaR = 'http://localhost:8080/reserva/r/buscarFecha/';
  private consultarReservaR = 'http://localhost:8080/reserva/r/consultarReserva/';
  private cancelarReservaR = 'http://localhost:8080/reserva/r/cancelarReserva/';

  obtenerReservas(): Observable<Reserva[]> {
    return this.httpClient.get<Reserva[]>(this.listaR);
  }

  buscarReserva(idReserva: number): Observable<any> {
    return this.httpClient.get(`${this.buscarIdR}`, {
      params: { idReserva }
    });
  }

  consultarReserva(idReserva: number): Observable<any> {
    return this.httpClient.get(`${this.consultarReservaR}`, {
      params: { idReserva }
    });
  }

  buscarPorEstado(estado: string): Observable<any> {
    return this.httpClient.get(`${this.buscarEstadoR}`, {
      params: { estado }
    });
  }

  buscarPorFecha(fechaReserva: string): Observable<any> {
    return this.httpClient.get(`${this.buscarFechaR}`, {
      params: { fechaReserva }
    });
  }

  cancelarReserva(idReserva: number): Observable<any> {
    return this.httpClient.put(`${this.cancelarReservaR}`, null, {
      params: { idReserva }
    });
  }

  eliminarReserva(idReserva: number): Observable<any> {
    return this.httpClient.delete(`${this.eliminarR}`, {
      params: { idReserva }
    });
  }

}