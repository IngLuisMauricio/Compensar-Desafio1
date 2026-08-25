export type UsersEntity = 'users' | 'employees';

export interface User {
  readonly document: number;
  readonly first_name: string;
  readonly last_name: string;
  readonly phone: number;
  readonly email: string;
  readonly address: string;
  readonly id_document_type: number;
  readonly id_role: number;
}

export interface Employee {
  readonly id?: number;
  readonly id_user: number;
  readonly id_area: number;
  readonly id_workday: number;
}

export interface UserRow extends Record<string, unknown> {
  readonly document: number;
  readonly first_name: string;
  readonly last_name: string;
  readonly phone: number;
  readonly email: string;
  readonly address: string;
  readonly document_type: string;
  readonly role: string;
}

export interface EmployeeRow extends Record<string, unknown> {
  readonly id?: number;
  readonly id_user: number;
  readonly id_area: number;
  readonly id_workday: number;
  readonly document_type: string;
  readonly document: number;
  readonly full_name: string;
  readonly area: string;
  readonly workday: string;
}
