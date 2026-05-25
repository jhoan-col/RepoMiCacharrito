import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuario } from '../entidades/usuario';

@Injectable({
  providedIn: 'root'
})
export class UsuarioService {

  private urlBase = 'http://localhost:8080/usuario/u';

  constructor(private httpClient: HttpClient) { }

  // NUEVO O ACTUALIZADO MÉTODO
  actualizarUsuario(id: number, usuario: Usuario): Observable<any> {
    return this.httpClient.put(`${this.urlBase}/actualizarUsuario/${id}`, usuario);
  }

  // ... (otros métodos que puedas tener)
}