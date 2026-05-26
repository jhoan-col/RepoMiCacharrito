import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../servicios/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class LoginComponent {
  usuario = '';
  contrasena = '';
  error = '';
  private returnUrl = '/administrador';

  constructor(
    private authService: AuthService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    const url = this.route.snapshot.queryParamMap.get('returnUrl');
    if (url) {
      this.returnUrl = url;
    }
  }

  iniciarSesion(): void {
    const acceso = this.authService.login(this.usuario, this.contrasena);

    if (!acceso) {
      this.error = 'Usuario o contraseña incorrectos';
      return;
    }

    this.error = '';
    this.router.navigateByUrl(this.returnUrl);
  }
}