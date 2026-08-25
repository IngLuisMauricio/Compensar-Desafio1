import { Component, input, output } from '@angular/core';

export interface TableColumn<T> {
  readonly key: keyof T | string;
  readonly label: string;
}

@Component({
  selector: 'app-data-table',
  standalone: true,
  templateUrl: './data-table.html',
  styleUrl: './data-table.scss'
})
export class DataTable<T extends Record<string, unknown>> {
  readonly columns = input.required<readonly TableColumn<T>[]>();
  readonly rows = input.required<readonly T[]>();
  readonly edit = output<T>();
  readonly remove = output<T>();

  value(row: T, key: keyof T | string): unknown {
    return row[key as keyof T] ?? '';
  }
}
