export interface UserApi {
  readonly document?: number | null;
  readonly first_name?: string | null;
  readonly last_name?: string | null;
  readonly phone?: number | null;
  readonly email?: string | null;
  readonly address?: string | null;
  readonly id_document_type?: number | null;
  readonly id_role?: number | null;
}

export interface EmployeeApi {
  readonly id?: number | null;
  readonly id_user?: number | null;
  readonly id_area?: number | null;
  readonly id_workday?: number | null;
}
