import { Routes } from '@angular/router';
import { AdministradorComponent } from './administrador/administrador';
import { ViajesComponent } from './viajes/viajes';
import { DestinoComponent } from './destino/destino';
import { ReservaComponent } from './reserva/reserva';

export const routes: Routes = [
  { path: '', redirectTo: 'viajes', pathMatch: 'full' },

  { path: 'viajes', component: ViajesComponent },
  { path: 'administrador', component: AdministradorComponent },
  { path: 'destino', component: DestinoComponent },
  { path: 'reserva', component: ReservaComponent },

  { path: '**', redirectTo: 'viajes' }
];