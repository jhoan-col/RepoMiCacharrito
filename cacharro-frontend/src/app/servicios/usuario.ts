import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuario } from '../entidades/usuario';

@Injectable({ providedIn: 'root' })
export class UsuarioService {

  private urlBase = 'http://localhost:8080/usuario/u';

  constructor(private httpClient: HttpClient) {}

  listarTodo(): Observable<Usuario[]> {
    return this.httpClient.get<Usuario[]>(`${this.urlBase}/listarTodo/`);
  }

  buscarPorCedula(cedula: string): Observable<any> {
    const params = new HttpParams().set('cedula', cedula);
    return this.httpClient.get(`${this.urlBase}/buscarCedula/`, { params });
  }

  consultarReservas(idUsuario: number): Observable<any> {
    const params = new HttpParams().set('idUsuario', idUsuario);
    return this.httpClient.get(`${this.urlBase}/consultarReserva/`, { params });
  }

  guardar(usuario: any): Observable<any> {
    return this.httpClient.post(`${this.urlBase}/guardarUsuario/`, usuario);
  }

  actualizarUsuario(idUsuario: number, usuario: Usuario): Observable<any> {
    const params = new HttpParams().set('idUsuario', idUsuario);
    return this.httpClient.put(`${this.urlBase}/actualizarUsuario/`, usuario, { params });
  }

  eliminar(idUsuario: number): Observable<any> {
    const params = new HttpParams().set('idUsuario', idUsuario);
    return this.httpClient.delete(`${this.urlBase}/eliminarUsuario/`, { params, responseType: 'text' });
  }

  cancelarReserva(idReserva: number, idUsuario: number): Observable<any> {
    const params = new HttpParams()
      .set('idReserva', idReserva)
      .set('idUsuario', idUsuario);
    return this.httpClient.put(`${this.urlBase}/cancelarReserva/`, null, { params, responseType: 'text' });
  }
}