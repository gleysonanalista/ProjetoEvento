import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../../../core/api.config';
import { Evento, Page } from '../models/event.model';

@Injectable({ providedIn: 'root' })
export class EventService {
  private http = inject(HttpClient);

  list(page: number, size: number): Observable<Page<Evento>> {
    return this.http.get<Page<Evento>>(API_URL, { params: { page, size } });
  }

  get(id: number): Observable<Evento> {
    return this.http.get<Evento>(`${API_URL}/${id}`);
  }

  create(evento: Evento): Observable<Evento> {
    return this.http.post<Evento>(API_URL, evento);
  }

  update(id: number, evento: Evento): Observable<Evento> {
    return this.http.put<Evento>(`${API_URL}/${id}`, evento);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${API_URL}/${id}`);
  }
}
