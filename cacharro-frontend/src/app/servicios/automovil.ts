import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Automovil } from '../entidades/automovil';

@Injectable({ providedIn: 'root' })
export class AutomovilService {

    constructor(private httpClient: HttpClient) {}

    private base = 'http://localhost:8080/automovil/a';

    listarTodo(): Observable<Automovil[]> {
        return this.httpClient.get<Automovil[]>(`${this.base}/listarTodo/`);
    }

    guardar(automovil: Automovil): Observable<Automovil> {
        return this.httpClient.post<Automovil>(`${this.base}/guardarAutomovil/`, automovil);
    }

    actualizar(idAutomovil: number, automovil: Automovil): Observable<any> {
        const params = new HttpParams().set('idAutomovil', idAutomovil.toString());
        return this.httpClient.put(`${this.base}/actualizarAutomovil/`, automovil, { params });
    }

    eliminar(idAutomovil: number): Observable<string> {
        const params = new HttpParams().set('idAutomovil', idAutomovil.toString());
        return this.httpClient.delete(`${this.base}/eliminarAutomovil/`, { params, responseType: 'text' });
    }
}