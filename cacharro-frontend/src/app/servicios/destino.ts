import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Destino } from '../entidades/destino';

@Injectable({
  providedIn: 'root',
})
export class DestinoService {
  constructor(private httpClient: HttpClient) {}

  private listaD = 'http://localhost:8080/destino/d/listarTodo/';
  private guardarD = 'http://localhost:8080/destino/d/guardarDestino/';
  private actualizarD = 'http://localhost:8080/destino/d/actualizarDestino/';
  private eliminarD = 'http://localhost:8080/destino/d/eliminarDestino/';
  private buscarIdD = 'http://localhost:8080/destino/d/buscarId/';
  private buscarNombreD = 'http://localhost:8080/destino/d/buscarNombre/';
  private buscarTarifaD = 'http://localhost:8080/destino/d/buscarTarifa/';

  obtenerDestinos(): Observable<Destino[]> {
    return this.httpClient.get<Destino[]>(this.listaD);
  }

  guardarDestino(destino: Destino): Observable<any> {
    return this.httpClient.post(this.guardarD, destino);
  }

  actualizarDestino(idDestino: string, destino: Destino): Observable<any> {
    const params = new HttpParams().set('idDestino', idDestino);
    return this.httpClient.put(this.actualizarD, destino, { params });
  }

  eliminarDestino(idDestino: string): Observable<any> {
    return this.httpClient.delete(this.eliminarD, {
      params: { idDestino },
    });
  }

  buscarDestino(idDestino: string): Observable<any> {
    return this.httpClient.get(this.buscarIdD, {
      params: { idDestino },
    });
  }

  buscarPorNombre(nombreDestino: string): Observable<any> {
    return this.httpClient.get(this.buscarNombreD, {
      params: { nombreDestino },
    });
  }

  buscarTarifa(idDestino: string): Observable<any> {
    return this.httpClient.get(this.buscarTarifaD, {
      params: { idDestino },
    });
  }
}