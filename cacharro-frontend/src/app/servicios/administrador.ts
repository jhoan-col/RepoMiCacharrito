import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Administrador } from '../entidades/administradores';

@Injectable({
    providedIn: 'root',
})
export class AdministradorService {

    constructor(private httpClient: HttpClient) { }

    private listaA = 'http://localhost:8080/administrador/a/listarTodo/';
    private guardarA = 'http://localhost:8080/administrador/a/guardarAdministrador/';
    private eliminarA = 'http://localhost:8080/administrador/a/eliminarAdministrador/';
    private buscarIdA = 'http://localhost:8080/administrador/a/buscarId/';
    private buscarUsuarioA = 'http://localhost:8080/administrador/a/buscarUsuario/';
    private loginA = 'http://localhost:8080/administrador/a/login/';
    private reservasDiaUrl = 'http://localhost:8080/administrador/a/listarReservasDia/';
    private registrarPagoUrl = 'http://localhost:8080/administrador/a/registrarPago/';
    private cancelarReservacionUrl = 'http://localhost:8080/administrador/a/cancelarReservacion/';
    private realizarReservacionUrl = 'http://localhost:8080/administrador/a/realizarReservacion/';
    private reservasPorViajeUrl = 'http://localhost:8080/administrador/a/reservasPorViaje/';
    private viajesPorAutomovilUrl = 'http://localhost:8080/administrador/a/viajesPorAutomovil/';
    private usuariosPorViajeUrl = 'http://localhost:8080/administrador/a/usuariosPorViaje/';

    obtenerAdministradores(): Observable<Administrador[]> {
        return this.httpClient.get<Administrador[]>(this.listaA);
    }

    guardarAdministrador(administrador: Administrador): Observable<Administrador> {
        return this.httpClient.post<Administrador>(this.guardarA, administrador);
    }

    eliminarAdministrador(idAdministrador: number): Observable<string> {
        const params = new HttpParams().set('idAdministrador', idAdministrador.toString());
        return this.httpClient.delete(this.eliminarA, { params, responseType: 'text' });
    }

    buscarAdministradorPorId(idAdministrador: number): Observable<Administrador | string> {
        const params = new HttpParams().set('idAdministrador', idAdministrador.toString());
        return this.httpClient.get<Administrador | string>(this.buscarIdA, { params });
    }

    buscarAdministradorPorUsuario(usuario: string): Observable<Administrador | string> {
        const params = new HttpParams().set('usuario', usuario);
        return this.httpClient.get<Administrador | string>(this.buscarUsuarioA, { params });
    }

    iniciarSesion(usuario: string, contrasena: string): Observable<Administrador | string> {
        return this.httpClient.post<Administrador | string>(this.loginA, {
            usuario: usuario,
            contraseña: contrasena
        });
    }

    obtenerReservasDelDia(): Observable<any[]> {
        return this.httpClient.get<any[]>(this.reservasDiaUrl);
    }

    registrarPago(idReserva: number): Observable<string> {
        const params = new HttpParams().set('idReserva', idReserva.toString());
        return this.httpClient.put(this.registrarPagoUrl, null, { params, responseType: 'text' });
    }

    cancelarReservacion(idReserva: number): Observable<string> {
        const params = new HttpParams().set('idReserva', idReserva.toString());
        return this.httpClient.put(this.cancelarReservacionUrl, null, { params, responseType: 'text' });
    }

    realizarReservacion(reservaData: any): Observable<any> {
        let params = new HttpParams()
            .set('idUsuario', reservaData.idUsuario.toString())
            .set('idAdministrador', reservaData.idAdministrador.toString())
            .set('idViaje', reservaData.idViaje.toString());
        return this.httpClient.post(this.realizarReservacionUrl, null, { params });
    }

    obtenerReservasPorViaje(idViaje: number): Observable<any[]> {
        const params = new HttpParams().set('idViaje', idViaje.toString());
        return this.httpClient.get<any[]>(this.reservasPorViajeUrl, { params });
    }

    obtenerViajesPorAutomovil(idAutomovil: number): Observable<any[]> {
        const params = new HttpParams().set('idAutomovil', idAutomovil.toString());
        return this.httpClient.get<any[]>(this.viajesPorAutomovilUrl, { params });
    }

    obtenerUsuariosPorViaje(idViaje: number): Observable<any[]> {
        const params = new HttpParams().set('idViaje', idViaje.toString());
        return this.httpClient.get<any[]>(this.usuariosPorViajeUrl, { params });
    }
}