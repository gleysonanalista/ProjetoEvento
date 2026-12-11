import { Component } from '@angular/core';

@Component({
  selector: 'app-spinner',
  template: `
    <div class="text-center my-4">
      <div class="spinner-border text-primary" role="status">
        <span class="visually-hidden">Carregando...</span>
      </div>
    </div>
  `,
})
export class Spinner {}
