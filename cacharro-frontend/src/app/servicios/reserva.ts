import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Reserva } from '../entidades/reserva';
import { Usuario } from '../entidades/usuario';

@Injectable({
  providedIn: 'root',
})
export class ReservaService {

  constructor(private httpClient: HttpClient) { }

  private urlBase = 'http://localhost:8080/reserva/r';

  obtenerReservas(): Observable<Reserva[]> {
    return this.httpClient.get<Reserva[]>(`${this.urlBase}/listarTodo/`);
  }

  crearReserva(reserva: Reserva): Observable<any> {
    return this.httpClient.post(`${this.urlBase}/guardarReserva`, reserva);
  }

  actualizarReserva(id: number, reserva: Reserva): Observable<any> {
    return this.httpClient.put(`${this.urlBase}/actualizarReserva/${id}`, reserva);
  }

  cancelarReserva(idReserva: number): Observable<any> {
    return this.httpClient.put(`${this.urlBase}/cancelarReserva/${idReserva}`, null);
  }

  registrarPago(idReserva: number): Observable<any> {
    return this.httpClient.put(`${this.urlBase}/pagar/${idReserva}`, null);
  }

  buscarReserva(idReserva: number): Observable<any> {
    return this.httpClient.get(`${this.urlBase}/buscarId/`, { params: { idReserva } });
  }

  consultarReserva(idReserva: number): Observable<any> {
    return this.httpClient.get(`${this.urlBase}/consultarReserva/`, { params: { idReserva } });
  }

  buscarPorEstado(estado: string): Observable<any> {
    return this.httpClient.get(`${this.urlBase}/buscarPorEstado/`, { params: { estado } });
  }

  buscarPorCedula(cedula: string): Observable<Reserva[]> {
    return this.httpClient.get<Reserva[]>(`${this.urlBase}/buscarPorCedula/${cedula}`);
  }

  buscarPorFecha(fecha: string): Observable<Reserva[]> {
    return this.httpClient.get<Reserva[]>(`${this.urlBase}/buscarPorFecha/`, { params: { fecha } });
  }

  eliminarReserva(idReserva: number): Observable<any> {
    return this.httpClient.delete(`${this.urlBase}/eliminarReserva/${idReserva}`);
  }

  // Para usuarios-automovil
  obtenerViajesPorAutomovil(idAutomovil: number): Observable<any[]> {
    return this.httpClient.get<any[]>(`${this.urlBase}/viajesPorAutomovil/${idAutomovil}`);
  }

  obtenerUsuariosPorViaje(idViaje: number): Observable<Usuario[]> {
    return this.httpClient.get<Usuario[]>(`${this.urlBase}/usuariosPorViaje/${idViaje}`);
  }
}