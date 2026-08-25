import { Component, OnDestroy, OnInit, computed, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Subscription, finalize } from 'rxjs';

import { TableColumn } from '../../../shared/ui/molecules/data-table/data-table';
import { CkButton } from '../../../shared/ui/atoms/ck-button/ck-button';
import { CkField } from '../../../shared/ui/atoms/ck-field/ck-field';
import { DataTable } from '../../../shared/ui/molecules/data-table/data-table';
import {
  BASIC_DATA_CONFIGS,
  BasicDataConfig,
  BasicDataEntity,
  BasicDataRecord,
  BasicRecord,
  Workday
} from '../domain/basic-data.models';
import { BasicDataFacade } from '../application/basic-data.facade';

type Row = Record<string, unknown> & { id?: number };
type WorkdayOption = Readonly<{ code: string; label: string }>;

@Component({
  selector: 'app-basic-data-page',
  standalone: true,
  imports: [ReactiveFormsModule, CkButton, CkField, DataTable],
  templateUrl: './basic-data-page.html',
  styleUrl: './basic-data-page.scss'
})
export class BasicDataPage implements OnInit, OnDestroy {
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly formBuilder = inject(FormBuilder);
  private readonly service = inject(BasicDataFacade);
  private readonly subscription = new Subscription();

  protected readonly config = signal<BasicDataConfig>(BASIC_DATA_CONFIGS.roles);
  protected readonly rows = signal<Row[]>([]);
  protected readonly selectedId = signal<number | null>(null);
  protected readonly loading = signal(false);
  protected readonly message = signal('');
  protected readonly workdayOptions: readonly WorkdayOption[] = [
    { code: 'MON', label: 'Lunes' },
    { code: 'TUE', label: 'Martes' },
    { code: 'WED', label: 'Miercoles' },
    { code: 'THU', label: 'Jueves' },
    { code: 'FRI', label: 'Viernes' },
    { code: 'SAT', label: 'Sabado' },
    { code: 'SUN', label: 'Domingo' }
  ];

  protected readonly form = this.formBuilder.nonNullable.group({
    name: ['', Validators.required],
    start_hour: ['08:00', Validators.required],
    end_hour: ['17:00', Validators.required],
    work_days: ['MON,TUE,WED,THU,FRI', Validators.required]
  });

  protected readonly columns = computed<readonly TableColumn<Row>[]>(() =>
    this.config().isWorkday
      ? [
          { key: 'id', label: 'ID' },
          { key: 'start_hour', label: 'Inicio' },
          { key: 'end_hour', label: 'Fin' },
          { key: 'work_days', label: 'Dias' }
        ]
      : [
          { key: 'id', label: 'ID' },
          { key: 'name', label: 'Nombre' }
        ]
  );

  ngOnInit(): void {
    this.subscription.add(
      this.route.paramMap.subscribe((params) => {
        const entity = params.get('entity') as BasicDataEntity | null;
        if (!entity || !(entity in BASIC_DATA_CONFIGS)) {
          void this.router.navigate(['/datos-basicos/roles']);
          return;
        }

        this.config.set(BASIC_DATA_CONFIGS[entity]);
        this.resetForm();
        this.load();
      })
    );
  }

  ngOnDestroy(): void {
    this.subscription.unsubscribe();
  }

  submit(): void {
    if (this.form.invalid || this.loading()) {
      this.form.markAllAsTouched();
      return;
    }

    const payload = this.buildPayload();
    const selectedId = this.selectedId();
    const request = selectedId
      ? this.service.update(this.config().entity, selectedId, payload)
      : this.service.create(this.config().entity, payload);

    this.loading.set(true);
    request.pipe(finalize(() => this.loading.set(false))).subscribe({
      next: () => {
        this.message.set(selectedId ? 'Registro actualizado.' : 'Registro creado.');
        this.resetForm();
        this.load();
      },
      error: () => this.message.set('No fue posible guardar el registro.')
    });
  }

  edit(row: Row): void {
    this.selectedId.set(Number(row.id));
    if (this.config().isWorkday) {
      this.form.patchValue({
        start_hour: String(row['start_hour']).slice(0, 5),
        end_hour: String(row['end_hour']).slice(0, 5),
        work_days: String(row['work_days'] ?? '')
      });
      return;
    }

    this.form.patchValue({ name: String(row['name'] ?? '') });
  }

  remove(row: Row): void {
    const id = Number(row.id);
    if (!id || this.loading()) {
      return;
    }

    this.loading.set(true);
    this.service
      .remove(this.config().entity, id)
      .pipe(finalize(() => this.loading.set(false)))
      .subscribe({
        next: () => {
          this.message.set('Registro eliminado.');
          this.load();
        },
        error: () => this.message.set('No fue posible eliminar el registro.')
      });
  }

  resetForm(): void {
    this.selectedId.set(null);
    this.message.set('');
    this.form.reset({ name: '', start_hour: '08:00', end_hour: '17:00', work_days: 'MON,TUE,WED,THU,FRI' });
  }

  protected hasWorkDay(code: string): boolean {
    return this.selectedWorkDays().includes(code);
  }

  protected toggleWorkDay(code: string, event: Event): void {
    const checked = event.target instanceof HTMLInputElement && event.target.checked;
    const days = this.selectedWorkDays().filter((day) => day !== code);
    if (checked) {
      days.push(code);
    }
    const orderedDays = this.workdayOptions.map((option) => option.code).filter((day) => days.includes(day));
    this.form.patchValue({ work_days: orderedDays.join(',') });
  }

  private load(): void {
    this.loading.set(true);
    this.service
      .list(this.config().entity)
      .pipe(finalize(() => this.loading.set(false)))
      .subscribe({
        next: (records) => this.rows.set(records as unknown as Row[]),
        error: () => this.message.set('No fue posible consultar los registros.')
      });
  }

  private buildPayload(): BasicDataRecord {
    const value = this.form.getRawValue();
    if (this.config().isWorkday) {
      return {
        start_hour: value.start_hour,
        end_hour: value.end_hour,
        work_days: value.work_days
      } satisfies Workday;
    }

    return { name: value.name } satisfies BasicRecord;
  }

  private selectedWorkDays(): string[] {
    return this.form.controls.work_days.value.split(',').filter(Boolean);
  }
}
