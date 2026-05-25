import { Routes } from '@angular/router';
import { AdministradorComponent } from './administrador/administrador';
import { ViajesComponent } from './viajes/viajes';
import { UsuarioComponent } from './usuario/usuario';
import { AutomovilComponent } from './automovil/automovil';

export const routes: Routes = [
  { path: '', redirectTo: 'viajes', pathMatch: 'full' },
  { path: 'viajes', component: ViajesComponent },
  { path: 'administrador', component: AdministradorComponent },
  { path: 'usuario', component: UsuarioComponent },
  { path: 'automovil', component: AutomovilComponent },
  { path: '**', redirectTo: 'viajes' }
];