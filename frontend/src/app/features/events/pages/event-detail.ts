import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { ErrorAlert } from '../../../shared/components/error-alert';
import { Spinner } from '../../../shared/components/spinner';
import { Evento } from '../models/event.model';
import { EventService } from '../services/event.service';

@Component({
  selector: 'app-event-detail',
  imports: [RouterLink, DatePipe, Spinner, ErrorAlert],
  template: `
    <h2>Detalhes do evento</h2>
    <app-error-alert [message]="error()" />

    @if (loading()) {
      <app-spinner />
    } @else if (evento(); as e) {
      <div class="card mb-3">
        <div class="card-body">
          <h4 class="card-title">{{ e.titulo }}</h4>
          <p class="card-text">{{ e.descricao || 'Sem descrição.' }}</p>
          <dl class="row mb-0">
            <dt class="col-sm-2">Data/hora</dt>
            <dd class="col-sm-10">{{ e.dataHora | date: 'dd/MM/yyyy HH:mm' }}</dd>
            <dt class="col-sm-2">Local</dt>
            <dd class="col-sm-10">{{ e.local || '-' }}</dd>
          </dl>
        </div>
      </div>
      <a class="btn btn-primary me-2" [routerLink]="['/events', e.id, 'edit']">Editar</a>
    }
    <a class="btn btn-outline-secondary" routerLink="/events">Voltar</a>
  `,
})
export class EventDetail {
  private service = inject(EventService);
  private route = inject(ActivatedRoute);

  loading = signal(true);
  error = signal<string | null>(null);
  evento = signal<Evento | null>(null);

  constructor() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.service.get(id).subscribe({
      next: (e) => {
        this.evento.set(e);
        this.loading.set(false);
      },
      error: (err: Error) => {
        this.error.set(err.message);
        this.loading.set(false);
      },
    });
  }
}
