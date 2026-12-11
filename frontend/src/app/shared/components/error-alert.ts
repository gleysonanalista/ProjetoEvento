import { Component, input } from '@angular/core';

@Component({
  selector: 'app-error-alert',
  template: `@if (message()) { <div class="alert alert-danger" role="alert">{{ message() }}</div> }`,
})
export class ErrorAlert {
  message = input<string | null>(null);
}
