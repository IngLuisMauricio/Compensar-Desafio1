import { Employee, User } from '../domain/users.models';
import { EmployeeApi, UserApi } from './users.dtos';

export function mapUserApi(response: UserApi): User {
  return {
    document: response.document ?? 0,
    first_name: response.first_name ?? '',
    last_name: response.last_name ?? '',
    phone: response.phone ?? 0,
    email: response.email ?? '',
    address: response.address ?? '',
    id_document_type: response.id_document_type ?? 0,
    id_role: response.id_role ?? 0
  };
}

export function mapUserRequest(user: User): UserApi {
  return { ...user };
}

export function mapEmployeeApi(response: EmployeeApi): Employee {
  return {
    id: response.id ?? undefined,
    id_user: response.id_user ?? 0,
    id_area: response.id_area ?? 0,
    id_workday: response.id_workday ?? 0
  };
}

export function mapEmployeeRequest(employee: Employee): EmployeeApi {
  return { ...employee };
}
