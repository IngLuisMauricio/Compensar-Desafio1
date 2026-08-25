import { Component, input } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-ck-field',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <label class="field">
      <span>{{ label() }}</span>
      <ng-content />
    </label>
  `,
  styleUrl: './ck-field.scss'
})
export class CkField {
  readonly label = input.required<string>();
}
