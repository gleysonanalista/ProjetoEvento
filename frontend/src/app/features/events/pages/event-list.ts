import { DatePipe } from '@angular/common';
import { Component, computed, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ErrorAlert } from '../../../shared/components/error-alert';
import { Spinner } from '../../../shared/components/spinner';
import { Evento, Page } from '../models/event.model';
import { EventService } from '../services/event.service';

@Component({
  selector: 'app-event-list',
  imports: [RouterLink, DatePipe, Spinner, ErrorAlert],
  template: `
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h2 class="m-0">Eventos</h2>
      <a class="btn btn-primary" routerLink="/events/new">Novo evento</a>
    </div>

    <app-error-alert [message]="error()" />

    @if (loading()) {
      <app-spinner />
    } @else if (data(); as d) {
      @if (d.content.length === 0) {
        <div class="alert alert-info">Nenhum evento cadastrado.</div>
      } @else {
        <table class="table table-striped align-middle">
          <thead>
            <tr><th>Título</th><th>Data/hora</th><th>Local</th><th class="text-end">Ações</th></tr>
          </thead>
          <tbody>
            @for (e of d.content; track e.id) {
              <tr>
                <td>{{ e.titulo }}</td>
                <td>{{ e.dataHora | date: 'dd/MM/yyyy HH:mm' }}</td>
                <td>{{ e.local }}</td>
                <td class="text-end">
                  <a class="btn btn-sm btn-outline-secondary me-1" [routerLink]="['/events', e.id]">Detalhes</a>
                  <a class="btn btn-sm btn-outline-primary me-1" [routerLink]="['/events', e.id, 'edit']">Editar</a>
                  <button class="btn btn-sm btn-outline-danger" (click)="remove(e)">Excluir</button>
                </td>
              </tr>
            }
          </tbody>
        </table>

        <nav aria-label="Paginação">
          <ul class="pagination justify-content-center">
            <li class="page-item" [class.disabled]="d.number === 0">
              <button class="page-link" (click)="load(d.number - 1)">Anterior</button>
            </li>
            @for (p of pages(); track p) {
              <li class="page-item" [class.active]="p === d.number">
                <button class="page-link" (click)="load(p)">{{ p + 1 }}</button>
              </li>
            }
            <li class="page-item" [class.disabled]="d.number + 1 >= d.totalPages">
              <button class="page-link" (click)="load(d.number + 1)">Próxima</button>
            </li>
          </ul>
        </nav>
        <p class="text-center text-muted">{{ d.totalElements }} evento(s) no total</p>
      }
    }
  `,
})
export class EventList {
  private service = inject(EventService);

  readonly pageSize = 10;
  loading = signal(false);
  error = signal<string | null>(null);
  data = signal<Page<Evento> | null>(null);
  pages = computed(() => Array.from({ length: this.data()?.totalPages ?? 0 }, (_, i) => i));

  constructor() {
    this.load(0);
  }

  load(page: number) {
    this.loading.set(true);
    this.error.set(null);
    this.service.list(page, this.pageSize).subscribe({
      next: (d) => {
        this.data.set(d);
        this.loading.set(false);
      },
      error: (e: Error) => {
        this.error.set(e.message);
        this.loading.set(false);
      },
    });
  }

  remove(evento: Evento) {
    if (!confirm(`Excluir o evento "${evento.titulo}"?`)) return;
    const d = this.data();
    // se era o único item da página, volta para a anterior
    const target = d && d.content.length === 1 && d.number > 0 ? d.number - 1 : (d?.number ?? 0);
    this.service.delete(evento.id!).subscribe({
      next: () => this.load(target),
      error: (e: Error) => this.error.set(e.message),
    });
  }
}
