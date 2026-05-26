import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Viajes } from '../entidades/viajes';

@Injectable({
  providedIn: 'root',
})
export class ViajesService {

  constructor(private httpClient: HttpClient) { }

  private baseUrl = 'http://localhost:8080/viajes/v';

  obtenerViajes(): Observable<Viajes[]> {
    return this.httpClient.get<Viajes[]>(`${this.baseUrl}/listarTodo/`);
  }

  guardarViaje(viaje: any): Observable<any> {
    return this.httpClient.post(`${this.baseUrl}/guardarViaje/`, viaje);
  }

  actualizarViaje(idViaje: number, viaje: any): Observable<any> {
    const params = new HttpParams().set('idViaje', idViaje.toString());
    return this.httpClient.put(`${this.baseUrl}/actualizarViaje/`, viaje, { params });
  }

  eliminarViaje(idViaje: number): Observable<any> {
    const params = new HttpParams().set('idViaje', idViaje.toString());
    return this.httpClient.delete(`${this.baseUrl}/eliminarViaje/`, { params, responseType: 'text' });
  }

  buscarViaje(idViaje: number): Observable<any> {
    const params = new HttpParams().set('idViaje', idViaje.toString());
    return this.httpClient.get(`${this.baseUrl}/buscarId/`, { params });
  }

  buscarPorFecha(fecha: string): Observable<any> {
    const params = new HttpParams().set('fecha', fecha);
    return this.httpClient.get(`${this.baseUrl}/buscarFecha/`, { params });
  }

  buscarPorPuestos(puestosDisponibles: number): Observable<any> {
    const params = new HttpParams().set('puestosDisponibles', puestosDisponibles.toString());
    return this.httpClient.get(`${this.baseUrl}/buscarPuestos/`, { params });
  }
}