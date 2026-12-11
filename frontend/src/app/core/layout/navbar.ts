import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  template: `
    <nav class="navbar navbar-expand navbar-dark bg-dark">
      <div class="container">
        <a class="navbar-brand" routerLink="/events">Projeto Evento</a>
        <ul class="navbar-nav">
          <li class="nav-item">
            <a class="nav-link" routerLink="/events" routerLinkActive="active"
               [routerLinkActiveOptions]="{ exact: true }">Eventos</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" routerLink="/events/new" routerLinkActive="active">Novo evento</a>
          </li>
        </ul>
      </div>
    </nav>
  `,
})
export class Navbar {}
