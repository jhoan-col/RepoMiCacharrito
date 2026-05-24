import { Routes } from '@angular/router';
import { AdministradorComponent } from './administrador/administrador';
import { ViajesComponent } from './viajes/viajes';

export const routes: Routes = [
  { path: '', redirectTo: 'viajes', pathMatch: 'full' },
  { path: 'viajes', component: ViajesComponent },
  { path: 'administrador', component: AdministradorComponent },
  { path: '**', redirectTo: 'viajes' }
];