import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuario } from '../entidades/usuario';

@Injectable({ providedIn: 'root' })
export class UsuarioService {

  constructor(private httpClient: HttpClient) {}

  private base = 'http://localhost:8080/usuario/u';

  listarTodo(): Observable<Usuario[]> {
    return this.httpClient.get<Usuario[]>(`${this.base}/listarTodo/`);
  }

  guardar(usuario: Usuario): Observable<Usuario> {
    return this.httpClient.post<Usuario>(`${this.base}/guardarUsuario/`, usuario);
  }

  actualizar(idUsuario: number, usuario: Usuario): Observable<any> {
    const params = new HttpParams().set('idUsuario', idUsuario);
    return this.httpClient.put(`${this.base}/actualizarUsuario/`, usuario, { params });
  }

  eliminar(idUsuario: number): Observable<any> {
    const params = new HttpParams().set('idUsuario', idUsuario);
    return this.httpClient.delete(`${this.base}/eliminarUsuario/`, { params, responseType: 'text' });
  }
}