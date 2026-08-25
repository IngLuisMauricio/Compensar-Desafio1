import { Routes } from '@angular/router';

import { authGuard } from './shared/services/auth.guard';
import { AppShell } from './shared/ui/templates/app-shell/app-shell';

export const routes: Routes = [
  {
    path: 'login',
    loadComponent: () => import('./core/auth/presentation/login-page').then((m) => m.LoginPage)
  },
  {
    path: '',
    component: AppShell,
    canActivate: [authGuard],
    children: [
      { path: '', pathMatch: 'full', redirectTo: 'datos-basicos/roles' },
      {
        path: 'datos-basicos/:entity',
        loadComponent: () => import('./core/basic-data/presentation/basic-data-page').then((m) => m.BasicDataPage)
      },
      {
        path: 'usuarios/:entity',
        loadComponent: () => import('./core/users/presentation/users-page').then((m) => m.UsersPage)
      }
    ]
  },
  { path: '**', redirectTo: '' }
];
