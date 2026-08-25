import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';

import { ApiResponse, unwrapData } from '../../../shared/models/api-response';
import { ApiUrlService } from '../../../shared/services/api-url.service';
import { Employee, User } from '../domain/users.models';
import { EmployeeApi, UserApi } from './users.dtos';
import { mapEmployeeApi, mapEmployeeRequest, mapUserApi, mapUserRequest } from './users.mapper';

@Injectable({ providedIn: 'root' })
export class UsersService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = inject(ApiUrlService);

  listUsers(): Observable<User[]> {
    return this.http
      .get<ApiResponse<UserApi[]> | UserApi[]>(this.apiUrl.url('/users'))
      .pipe(map((response) => unwrapData(response).map(mapUserApi)));
  }

  createUser(payload: User): Observable<User> {
    return this.http
      .post<ApiResponse<UserApi> | UserApi>(this.apiUrl.url('/users'), mapUserRequest(payload))
      .pipe(map((response) => mapUserApi(unwrapData(response))));
  }

  updateUser(document: number, payload: User): Observable<User> {
    return this.http
      .put<ApiResponse<UserApi> | UserApi>(this.apiUrl.url(`/users/${document}`), mapUserRequest(payload))
      .pipe(map((response) => mapUserApi(unwrapData(response))));
  }

  deleteUser(document: number): Observable<void> {
    return this.http.delete<ApiResponse<null> | null>(this.apiUrl.url(`/users/${document}`)).pipe(map(() => undefined));
  }

  listEmployees(): Observable<Employee[]> {
    return this.http
      .get<ApiResponse<EmployeeApi[]> | EmployeeApi[]>(this.apiUrl.url('/employees'))
      .pipe(map((response) => unwrapData(response).map(mapEmployeeApi)));
  }

  createEmployee(payload: Employee): Observable<Employee> {
    return this.http
      .post<ApiResponse<EmployeeApi> | EmployeeApi>(this.apiUrl.url('/employees'), mapEmployeeRequest(payload))
      .pipe(map((response) => mapEmployeeApi(unwrapData(response))));
  }

  updateEmployee(id: number, payload: Employee): Observable<Employee> {
    return this.http
      .put<ApiResponse<EmployeeApi> | EmployeeApi>(this.apiUrl.url(`/employees/${id}`), mapEmployeeRequest(payload))
      .pipe(map((response) => mapEmployeeApi(unwrapData(response))));
  }

  deleteEmployee(id: number): Observable<void> {
    return this.http.delete<ApiResponse<null> | null>(this.apiUrl.url(`/employees/${id}`)).pipe(map(() => undefined));
  }
}
