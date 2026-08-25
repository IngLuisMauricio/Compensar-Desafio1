import { Component, input } from '@angular/core';

export type ButtonVariant = 'primary' | 'secondary' | 'ghost' | 'danger';
export type ButtonIcon = 'add' | 'save' | 'reset' | 'close' | 'delete' | 'edit' | 'enter';

@Component({
  selector: 'app-ck-button',
  standalone: true,
  template: `
    <button [class]="'button button--' + variant()" [type]="type()" [disabled]="disabled()">
      <span class="button__icon" aria-hidden="true">{{ iconSymbol() }}</span>
      <span><ng-content /></span>
    </button>
  `,
  styleUrl: './ck-button.scss'
})
export class CkButton {
  readonly variant = input<ButtonVariant>('primary');
  readonly type = input<'button' | 'submit'>('button');
  readonly disabled = input(false);
  readonly icon = input<ButtonIcon>('add');

  protected iconSymbol(): string {
    const icons: Record<ButtonIcon, string> = {
      add: '+',
      save: 'v',
      reset: '*',
      close: 'x',
      delete: '-',
      edit: '/',
      enter: '>'
    };

    return icons[this.icon()];
  }
}
