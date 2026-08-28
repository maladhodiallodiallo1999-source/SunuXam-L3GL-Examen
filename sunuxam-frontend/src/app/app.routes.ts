import { Routes } from '@angular/router';
import { Register } from './features/auth/register/register';
import { Login } from './features/auth/login/login';
import { ConcoursList } from './features/concours/concours-list/concours-list';
import { DeposerCandidature } from './features/candidature/deposer-candidature/deposer-candidature';
import { MesCandidatures } from './features/candidature/mes-candidatures/mes-candidatures';
import { AdminLayout } from './features/admin/admin-layout/admin-layout';
import { UsersList } from './features/admin/users-list/users-list';
import { ConcoursAdmin } from './features/admin/concours-admin/concours-admin';
import { CandidaturesAdmin } from './features/admin/candidatures-admin/candidatures-admin';

export const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'register', component: Register },
  { path: 'login', component: Login },
  { path: 'concours', component: ConcoursList },
  { path: 'candidature/deposer/:concoursId', component: DeposerCandidature },
  { path: 'mes-candidatures', component: MesCandidatures },
  {
    path: 'admin',
    component: AdminLayout,
    children: [
      { path: 'users', component: UsersList },
      { path: 'concours', component: ConcoursAdmin },
      { path: 'candidatures', component: CandidaturesAdmin }
    ]
  }
];
