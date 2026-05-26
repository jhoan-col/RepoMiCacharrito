import { HttpClient, HttpParams } from '@angular/common/http';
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
    private adminUrlBase = 'http://localhost:8080/administrador/a';

    obtenerReservas(): Observable<Reserva[]> {
        return this.httpClient.get<Reserva[]>(`${this.urlBase}/listarTodo/`);
    }

    crearReserva(reserva: any): Observable<any> {
        return this.httpClient.post(`${this.urlBase}/guardarReserva/`, reserva);
    }

    actualizarReserva(id: number, reserva: any): Observable<any> {
        const params = new HttpParams().set('idReserva', id.toString());
        return this.httpClient.put(`${this.urlBase}/actualizarReserva/`, reserva, { params });
    }

    eliminarReserva(idReserva: number): Observable<string> {
        const params = new HttpParams().set('idReserva', idReserva.toString());
        return this.httpClient.delete(`${this.urlBase}/eliminarReserva/`, { params, responseType: 'text' });
    }

    cancelarReserva(idReserva: number): Observable<string> {
        const params = new HttpParams().set('idReserva', idReserva.toString());
        return this.httpClient.put(`${this.urlBase}/cancelarReserva/`, null, { params, responseType: 'text' });
    }

    registrarPago(idReserva: number): Observable<string> {
        const params = new HttpParams().set('idReserva', idReserva.toString());
        return this.httpClient.put(`${this.urlBase}/registrarPago/`, null, { params, responseType: 'text' });
    }

    obtenerViajesPorAutomovil(idAutomovil: number): Observable<any[]> {
        const params = new HttpParams().set('idAutomovil', idAutomovil.toString());
        return this.httpClient.get<any[]>(`${this.adminUrlBase}/viajesPorAutomovil/`, { params });
    }

    obtenerUsuariosPorViaje(idViaje: number): Observable<any[]> {
        const params = new HttpParams().set('idViaje', idViaje.toString());
        return this.httpClient.get<any[]>(`${this.adminUrlBase}/usuariosPorViaje/`, { params });
    }
}