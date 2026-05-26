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

    guardarDestino(destino: any): Observable<any> {
        return this.httpClient.post(this.guardarD, destino);
    }

    actualizarDestino(idDestino: number, destino: Destino): Observable<any> {
        const params = new HttpParams().set('idDestino', idDestino.toString());
        return this.httpClient.put(this.actualizarD, destino, { params });
    }

    eliminarDestino(idDestino: number): Observable<string> {
        const params = new HttpParams().set('idDestino', idDestino.toString());
        return this.httpClient.delete(this.eliminarD, { params, responseType: 'text' });
    }

    buscarDestino(idDestino: number): Observable<any> {
        const params = new HttpParams().set('idDestino', idDestino.toString());
        return this.httpClient.get(this.buscarIdD, { params });
    }

    buscarPorNombre(nombreDestino: string): Observable<any> {
        const params = new HttpParams().set('nombreDestino', nombreDestino);
        return this.httpClient.get(this.buscarNombreD, { params });
    }

    buscarTarifa(idDestino: number): Observable<any> {
        const params = new HttpParams().set('idDestino', idDestino.toString());
        return this.httpClient.get(this.buscarTarifaD, { params });
    }
}