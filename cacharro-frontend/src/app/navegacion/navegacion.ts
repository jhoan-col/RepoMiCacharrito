import { Component } from '@angular/core';
<<<<<<< HEAD
=======
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
>>>>>>> Sebastian

@Component({
  selector: 'app-navegacion',
  standalone: true,
<<<<<<< HEAD
  imports: [],
  templateUrl: './navegacion.html',
  styleUrl: './navegacion.css',
})
export class Navegacion {}
=======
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
>>>>>>> Sebastian
