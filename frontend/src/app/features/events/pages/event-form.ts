import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ErrorAlert } from '../../../shared/components/error-alert';
import { Spinner } from '../../../shared/components/spinner';
import { EventService } from '../services/event.service';

@Component({
  selector: 'app-event-form',
  imports: [ReactiveFormsModule, RouterLink, Spinner, ErrorAlert],
  template: `
    <h2>{{ id ? 'Editar evento' : 'Novo evento' }}</h2>
    <app-error-alert [message]="error()" />

    @if (loading()) {
      <app-spinner />
    } @else {
      <form [formGroup]="form" (ngSubmit)="submit()" novalidate>
        <div class="mb-3">
          <label class="form-label" for="titulo">Título *</label>
          <input id="titulo" class="form-control" formControlName="titulo"
                 [class.is-invalid]="invalid('titulo')" />
          @if (invalid('titulo')) { <div class="invalid-feedback">O título é obrigatório.</div> }
        </div>

        <div class="mb-3">
          <label class="form-label" for="descricao">Descrição</label>
          <textarea id="descricao" rows="3" class="form-control" formControlName="descricao"></textarea>
        </div>

        <div class="row">
          <div class="col-md-6 mb-3">
            <label class="form-label" for="dataHora">Data e hora *</label>
            <input id="dataHora" type="datetime-local" class="form-control" formControlName="dataHora"
                   [class.is-invalid]="invalid('dataHora')" />
            @if (invalid('dataHora')) { <div class="invalid-feedback">Informe a data e a hora.</div> }
          </div>
          <div class="col-md-6 mb-3">
            <label class="form-label" for="local">Local</label>
            <input id="local" class="form-control" formControlName="local" />
          </div>
        </div>

        <button class="btn btn-primary me-2" type="submit" [disabled]="saving()">
          @if (saving()) { <span class="spinner-border spinner-border-sm me-1"></span> }
          Salvar
        </button>
        <a class="btn btn-outline-secondary" routerLink="/events">Cancelar</a>
      </form>
    }
  `,
})
export class EventForm {
  private fb = inject(FormBuilder);
  private service = inject(EventService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  id = this.route.snapshot.paramMap.get('id');
  loading = signal(false);
  saving = signal(false);
  error = signal<string | null>(null);

  form = this.fb.nonNullable.group({
    titulo: ['', Validators.required],
    descricao: [''],
    dataHora: ['', Validators.required],
    local: [''],
  });

  constructor() {
    if (this.id) {
      this.loading.set(true);
      this.service.get(+this.id).subscribe({
        next: (e) => {
          this.form.patchValue({
            titulo: e.titulo,
            descricao: e.descricao ?? '',
            dataHora: e.dataHora?.slice(0, 16) ?? '', // formato do datetime-local
            local: e.local ?? '',
          });
          this.loading.set(false);
        },
        error: (err: Error) => {
          this.error.set(err.message);
          this.loading.set(false);
        },
      });
    }
  }

  invalid(campo: 'titulo' | 'dataHora') {
    const c = this.form.controls[campo];
    return c.invalid && (c.touched || c.dirty);
  }

  submit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.saving.set(true);
    this.error.set(null);
    const body = this.form.getRawValue();
    const request = this.id ? this.service.update(+this.id, body) : this.service.create(body);
    request.subscribe({
      next: (e) => this.router.navigate(['/events', e.id]),
      error: (err: Error) => {
        this.error.set(err.message);
        this.saving.set(false);
      },
    });
  }
}
