import { Routes } from '@angular/router';
import { AdministradorComponent } from './administrador/administrador';
import { ViajesComponent } from './viajes/viajes';
<<<<<<< HEAD
=======
import { LoginComponent } from './autenticacion/login/login';
import { UsuariosAutomovilComponent } from './automovil/usuarios-automovil/usuarios-automovil';
import { DestinoComponent } from './destino/destino';
import { AutomovilComponent } from './automovil/automovil';
import { ReservaComponent } from './reserva/reserva'; 
import { adminGuard } from './guards/admin.guard';
import { UsuarioComponent } from './usuario/usuario'; // Importar el componente de usuario
>>>>>>> Sebastian

export const routes: Routes = [
  { path: '', redirectTo: 'viajes', pathMatch: 'full' },
  { path: 'viajes', component: ViajesComponent },
<<<<<<< HEAD
  { path: 'administrador', component: AdministradorComponent },
=======
  { path: 'login', component: LoginComponent },
  { path: 'mis-viajes', component: UsuarioComponent }, // RUTA AÑADIDA PARA "MIS VIAJES"
  { path: 'administrador', component: AdministradorComponent, canActivate: [adminGuard] },
  { path: 'usuarios-automovil', component: UsuariosAutomovilComponent },
  { path: 'administrar-destinos', component: DestinoComponent },
  { path: 'administrar-automoviles', component: AutomovilComponent },
  { path: 'reservas', component: ReservaComponent, canActivate: [adminGuard] }, // Es buena práctica proteger también esta ruta
>>>>>>> Sebastian
  { path: '**', redirectTo: 'viajes' }
];