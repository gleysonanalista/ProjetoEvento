export interface Evento {
  id?: number;
  titulo: string;
  descricao: string;
  dataHora: string; // ISO-8601, ex.: 2026-12-20T19:00:00
  local: string;
}

/** Formato do Page do Spring Data devolvido pelo GET /api/eventos */
export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  number: number; // página atual (0-based)
  size: number;
}
