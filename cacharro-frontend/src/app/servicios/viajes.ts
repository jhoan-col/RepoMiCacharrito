import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Viajes } from '../entidades/viajes';

@Injectable({
  providedIn: 'root',
})
export class ViajesService {

  constructor(private httpClient: HttpClient) { }

  private listaV = 'http://localhost:8080/viajes/v/listarTodo/';
  private guardarV = 'http://localhost:8080/viajes/v/guardarViaje/';
  private eliminarV = 'http://localhost:8080/viajes/v/eliminarViaje/';
  private buscarIdV = 'http://localhost:8080/viajes/v/buscarId/';
  private buscarFechaV = 'http://localhost:8080/viajes/v/buscarFecha/';
  private buscarPuestosV = 'http://localhost:8080/viajes/v/buscarPuestos/';

  obtenerViajes(): Observable<Viajes[]> {
    return this.httpClient.get<Viajes[]>(this.listaV);
  }

  guardarViaje(viaje: Viajes): Observable<any> {
    return this.httpClient.post(`${this.guardarV}`, viaje);
  }

  eliminarViaje(idViaje: number): Observable<any> {
    return this.httpClient.delete(`${this.eliminarV}`, {
      params: { idViaje }
    });
  }

  buscarViaje(idViaje: number): Observable<any> {
    return this.httpClient.get(`${this.buscarIdV}`, {
      params: { idViaje }
    });
  }

  buscarPorFecha(fecha: string): Observable<any> {
    return this.httpClient.get(`${this.buscarFechaV}`, {
      params: { fecha }
    });
  }

  buscarPorPuestos(puestosDisponibles: number): Observable<any> {
    return this.httpClient.get(`${this.buscarPuestosV}`, {
      params: { puestosDisponibles }
    });
  }
}