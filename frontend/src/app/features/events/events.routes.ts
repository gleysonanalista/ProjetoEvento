import { Routes } from '@angular/router';

// A ordem importa: 'new' precisa vir antes de ':id'.
export const EVENT_ROUTES: Routes = [
  { path: '', loadComponent: () => import('./pages/event-list').then((m) => m.EventList) },
  { path: 'new', loadComponent: () => import('./pages/event-form').then((m) => m.EventForm) },
  { path: ':id/edit', loadComponent: () => import('./pages/event-form').then((m) => m.EventForm) },
  { path: ':id', loadComponent: () => import('./pages/event-detail').then((m) => m.EventDetail) },
];
