import { Component, OnDestroy, OnInit, computed, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Observable, Subscription, finalize, forkJoin } from 'rxjs';

import { BasicRecord, Workday } from '../../basic-data/domain/basic-data.models';
import { BasicDataFacade } from '../../basic-data/application/basic-data.facade';
import { CkButton } from '../../../shared/ui/atoms/ck-button/ck-button';
import { CkField } from '../../../shared/ui/atoms/ck-field/ck-field';
import { DataTable, TableColumn } from '../../../shared/ui/molecules/data-table/data-table';
import { Employee, EmployeeRow, User, UserRow, UsersEntity } from '../domain/users.models';
import { UsersFacade } from '../application/users.facade';

@Component({
  selector: 'app-users-page',
  standalone: true,
  imports: [ReactiveFormsModule, CkButton, CkField, DataTable],
  templateUrl: './users-page.html',
  styleUrl: './users-page.scss'
})
export class UsersPage implements OnInit, OnDestroy {
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly formBuilder = inject(FormBuilder);
  private readonly usersService = inject(UsersFacade);
  private readonly basicDataService = inject(BasicDataFacade);
  private readonly subscription = new Subscription();

  protected readonly entity = signal<UsersEntity>('users');
  protected readonly users = signal<User[]>([]);
  protected readonly employees = signal<Employee[]>([]);
  protected readonly roles = signal<BasicRecord[]>([]);
  protected readonly documentTypes = signal<BasicRecord[]>([]);
  protected readonly areas = signal<BasicRecord[]>([]);
  protected readonly workdays = signal<Workday[]>([]);
  protected readonly selectedUserDocument = signal<number | null>(null);
  protected readonly selectedEmployeeId = signal<number | null>(null);
  protected readonly employeeModalOpen = signal(false);
  protected readonly loading = signal(false);
  protected readonly message = signal('');

  protected readonly userForm = this.formBuilder.nonNullable.group({
    document: [0, [Validators.required, Validators.min(1)]],
    first_name: ['', Validators.required],
    last_name: ['', Validators.required],
    phone: [0, [Validators.required, Validators.min(1)]],
    email: ['', [Validators.required, Validators.email]],
    address: ['', Validators.required],
    id_document_type: [0, [Validators.required, Validators.min(1)]],
    id_role: [0, [Validators.required, Validators.min(1)]]
  });

  protected readonly employeeForm = this.formBuilder.nonNullable.group({
    id_user: [0, [Validators.required, Validators.min(1)]],
    id_area: [0, [Validators.required, Validators.min(1)]],
    id_workday: [0, [Validators.required, Validators.min(1)]]
  });

  protected readonly title = computed(() => (this.entity() === 'users' ? 'Usuarios' : 'Empleados'));
  protected readonly userRows = computed<UserRow[]>(() =>
    this.users().map((user) => ({
      ...user,
      document_type: this.nameById(this.documentTypes(), user.id_document_type),
      role: this.nameById(this.roles(), user.id_role)
    }))
  );
  protected readonly employeeRows = computed<EmployeeRow[]>(() =>
    this.employees().map((employee) => {
      const user = this.users().find((item) => item.document === employee.id_user);
      return {
        ...employee,
        document: employee.id_user,
        document_type: user ? this.nameById(this.documentTypes(), user.id_document_type) : '',
        full_name: user ? `${user.first_name} ${user.last_name}` : '',
        area: this.nameById(this.areas(), employee.id_area),
        workday: this.workdayLabel(employee.id_workday)
      };
    })
  );
  protected readonly rows = computed(() => (this.entity() === 'users' ? this.userRows() : this.employeeRows()));
  protected readonly columns = computed<readonly TableColumn<Record<string, unknown>>[]>(() =>
    this.entity() === 'users'
      ? [
          { key: 'document', label: 'Documento' },
          { key: 'document_type', label: 'Tipo' },
          { key: 'first_name', label: 'Nombres' },
          { key: 'last_name', label: 'Apellidos' },
          { key: 'email', label: 'Correo' },
          { key: 'role', label: 'Rol' }
        ]
      : [
          { key: 'id', label: 'ID' },
          { key: 'document_type', label: 'Tipo Documento' },
          { key: 'document', label: 'Documento' },
          { key: 'full_name', label: 'Nombres y Apellidos' },
          { key: 'area', label: 'Area' },
          { key: 'workday', label: 'Jornada Laboral' }
        ]
  );

  ngOnInit(): void {
    this.loadReferences();
    this.subscription.add(
      this.route.paramMap.subscribe((params) => {
        const entity = params.get('entity') as UsersEntity | null;
        if (entity !== 'users' && entity !== 'employees') {
          void this.router.navigate(['/usuarios/users']);
          return;
        }

        this.entity.set(entity);
        this.resetForms();
        this.loadEntity();
      })
    );
  }

  ngOnDestroy(): void {
    this.subscription.unsubscribe();
  }

  submitUser(): void {
    if (this.userForm.invalid || this.loading()) {
      this.userForm.markAllAsTouched();
      return;
    }

    const payload = this.userForm.getRawValue();
    const selectedDocument = this.selectedUserDocument();
    const request = selectedDocument
      ? this.usersService.updateUser(selectedDocument, payload)
      : this.usersService.createUser(payload);

    this.loading.set(true);
    request.pipe(finalize(() => this.loading.set(false))).subscribe({
      next: () => {
        this.message.set(selectedDocument ? 'Usuario actualizado.' : 'Usuario creado.');
        this.resetForms();
        this.loadEntity();
      },
      error: () => this.message.set('No fue posible guardar el usuario.')
    });
  }

  openEmployeeModal(row?: Record<string, unknown>): void {
    this.selectedEmployeeId.set(row?.['id'] ? Number(row['id']) : null);
    this.employeeForm.reset({
      id_user: row?.['id_user'] ? Number(row['id_user']) : 0,
      id_area: row?.['id_area'] ? Number(row['id_area']) : 0,
      id_workday: row?.['id_workday'] ? Number(row['id_workday']) : 0
    });
    this.employeeModalOpen.set(true);
  }

  closeEmployeeModal(): void {
    this.employeeModalOpen.set(false);
    this.selectedEmployeeId.set(null);
  }

  submitEmployee(): void {
    if (this.employeeForm.invalid || this.loading()) {
      this.employeeForm.markAllAsTouched();
      return;
    }

    const payload = this.employeeForm.getRawValue() satisfies Employee;
    const selectedId = this.selectedEmployeeId();
    const request = selectedId
      ? this.usersService.updateEmployee(selectedId, payload)
      : this.usersService.createEmployee(payload);

    this.loading.set(true);
    request.pipe(finalize(() => this.loading.set(false))).subscribe({
      next: () => {
        this.message.set(selectedId ? 'Empleado actualizado.' : 'Empleado creado.');
        this.closeEmployeeModal();
        this.loadEntity();
      },
      error: () => this.message.set('No fue posible guardar el empleado.')
    });
  }

  edit(row: Record<string, unknown>): void {
    if (this.entity() === 'employees') {
      this.openEmployeeModal(row);
      return;
    }

    this.selectedUserDocument.set(Number(row['document']));
    this.userForm.reset({
      document: Number(row['document']),
      first_name: String(row['first_name'] ?? ''),
      last_name: String(row['last_name'] ?? ''),
      phone: Number(row['phone']),
      email: String(row['email'] ?? ''),
      address: String(row['address'] ?? ''),
      id_document_type: Number(row['id_document_type']),
      id_role: Number(row['id_role'])
    });
  }

  remove(row: Record<string, unknown>): void {
    if (this.loading()) {
      return;
    }

    this.loading.set(true);
    const request =
      this.entity() === 'users'
        ? this.usersService.deleteUser(Number(row['document']))
        : this.usersService.deleteEmployee(Number(row['id']));

    request.pipe(finalize(() => this.loading.set(false))).subscribe({
      next: () => {
        this.message.set('Registro eliminado.');
        this.loadEntity();
      },
      error: () => this.message.set('No fue posible eliminar el registro.')
    });
  }

  resetForms(): void {
    this.message.set('');
    this.selectedUserDocument.set(null);
    this.userForm.reset({
      document: 0,
      first_name: '',
      last_name: '',
      phone: 0,
      email: '',
      address: '',
      id_document_type: 0,
      id_role: 0
    });
    this.closeEmployeeModal();
  }

  private loadReferences(): void {
    forkJoin({
      users: this.usersService.listUsers(),
      roles: this.basicDataService.listOptions('roles'),
      documentTypes: this.basicDataService.listOptions('document-types'),
      areas: this.basicDataService.listOptions('areas'),
      workdays: this.basicDataService.listWorkdays()
    }).subscribe({
      next: ({ users, roles, documentTypes, areas, workdays }) => {
        this.users.set(users);
        this.roles.set(roles);
        this.documentTypes.set(documentTypes);
        this.areas.set(areas);
        this.workdays.set(workdays);
      },
      error: () => this.message.set('No fue posible cargar los catalogos.')
    });
  }

  private loadEntity(): void {
    this.loading.set(true);
    const request: Observable<User[] | Employee[]> =
      this.entity() === 'users' ? this.usersService.listUsers() : this.usersService.listEmployees();
    request.pipe(finalize(() => this.loading.set(false))).subscribe({
      next: (records) => {
        if (this.entity() === 'users') {
          this.users.set(records as User[]);
        } else {
          this.employees.set(records as Employee[]);
        }
      },
      error: () => this.message.set('No fue posible consultar los registros.')
    });
  }

  private nameById(records: BasicRecord[], id: number): string {
    return records.find((record) => record.id === id)?.name ?? '';
  }

  private workdayLabel(id: number): string {
    const workday = this.workdays().find((record) => record.id === id);
    return workday ? `${workday.start_hour} - ${workday.end_hour} (${workday.work_days})` : '';
  }
}
