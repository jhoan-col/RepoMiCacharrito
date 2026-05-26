import { Routes } from '@angular/router';
import { AdministradorComponent } from './administrador/administrador';
import { ViajesComponent } from './viajes/viajes';
import { LoginComponent } from './autenticacion/login/login';
import { UsuariosAutomovilComponent } from './automovil/usuarios-automovil/usuarios-automovil';
import { DestinoComponent } from './destino/destino';
import { AutomovilComponent } from './automovil/automovil';
import { ReservaComponent } from './reserva/reserva'; 
import { ViajesCrudComponent } from './viajes-crud/viajes-crud';
import { adminGuard } from './guards/admin.guard';
import { UsuarioComponent } from './usuario/usuario';

export const routes: Routes = [
  { path: '', redirectTo: 'viajes', pathMatch: 'full' },
  { path: 'viajes', component: ViajesComponent },
  { path: 'login', component: LoginComponent },
  { path: 'mis-viajes', component: UsuarioComponent },
  { path: 'administrador', component: AdministradorComponent, canActivate: [adminGuard] },
  { path: 'usuarios-automovil', component: UsuariosAutomovilComponent },
  { path: 'administrar-destinos', component: DestinoComponent },
  { path: 'administrar-automoviles', component: AutomovilComponent },
  { path: 'reservas', component: ReservaComponent, canActivate: [adminGuard] },
  { path: 'viajes-crud', component: ViajesCrudComponent, canActivate: [adminGuard] },
  { path: '**', redirectTo: 'viajes' }
];