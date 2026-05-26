import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-navegacion',
  standalone: true,
  imports: [RouterModule, CommonModule],
  templateUrl: './navegacion.html',
  styleUrls: ['./navegacion.css'],
})
export class NavegacionComponent {
  isLoggedIn(): boolean {
    // Cambia esto por tu lógica real de autenticación
    return false;
  }

  logout() {
    // Cambia esto por tu lógica real de logout
    alert('Sesión cerrada');
  }
}