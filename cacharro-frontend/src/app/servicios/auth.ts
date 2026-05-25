import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly storageKey = 'admin_auth';

  login(usuario: string, contrasena: string): boolean {
    const usuarioValido = usuario.trim() === 'admin';
    const contrasenaValida = contrasena.trim() === '1234';

    if (usuarioValido && contrasenaValida) {
      sessionStorage.setItem(this.storageKey, 'true');
      return true;
    }

    return false;
  }

  logout(): void {
    sessionStorage.removeItem(this.storageKey);
  }

  isAuthenticated(): boolean {
    return sessionStorage.getItem(this.storageKey) === 'true';
  }
}