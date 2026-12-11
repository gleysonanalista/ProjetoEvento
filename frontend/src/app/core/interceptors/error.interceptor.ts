import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';

/** Converte qualquer erro HTTP em um Error com mensagem amigável (usa o ErroResponse do backend). */
export const errorInterceptor: HttpInterceptorFn = (req, next) =>
  next(req).pipe(
    catchError((err: HttpErrorResponse) => {
      let msg: string;
      if (err.status === 0) {
        msg = 'Não foi possível conectar ao servidor. Tente novamente.';
      } else {
        msg = err.error?.mensagem ?? `Erro inesperado (${err.status}).`;
        const detalhes = err.error?.detalhes;
        if (detalhes) {
          msg += ' ' + Object.entries(detalhes).map(([campo, m]) => `${campo}: ${m}`).join('; ');
        }
      }
      return throwError(() => new Error(msg));
    }),
  );
