import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';

import { ApiResponse, unwrapData } from '../../../shared/models/api-response';
import { ApiUrlService } from '../../../shared/services/api-url.service';
import { Employee, User } from '../domain/users.models';

@Injectable({ providedIn: 'root' })
export class UsersService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = inject(ApiUrlService);

  listUsers(): Observable<User[]> {
    return this.http.get<ApiResponse<User[]> | User[]>(this.apiUrl.url('/users')).pipe(map((response) => unwrapData(response)));
  }

  createUser(payload: User): Observable<User> {
    return this.http.post<ApiResponse<User> | User>(this.apiUrl.url('/users'), payload).pipe(map((response) => unwrapData(response)));
  }

  updateUser(document: number, payload: User): Observable<User> {
    return this.http
      .put<ApiResponse<User> | User>(this.apiUrl.url(`/users/${document}`), payload)
      .pipe(map((response) => unwrapData(response)));
  }

  deleteUser(document: number): Observable<void> {
    return this.http.delete<ApiResponse<null> | null>(this.apiUrl.url(`/users/${document}`)).pipe(map(() => undefined));
  }

  listEmployees(): Observable<Employee[]> {
    return this.http
      .get<ApiResponse<Employee[]> | Employee[]>(this.apiUrl.url('/employees'))
      .pipe(map((response) => unwrapData(response)));
  }

  createEmployee(payload: Employee): Observable<Employee> {
    return this.http
      .post<ApiResponse<Employee> | Employee>(this.apiUrl.url('/employees'), payload)
      .pipe(map((response) => unwrapData(response)));
  }

  updateEmployee(id: number, payload: Employee): Observable<Employee> {
    return this.http
      .put<ApiResponse<Employee> | Employee>(this.apiUrl.url(`/employees/${id}`), payload)
      .pipe(map((response) => unwrapData(response)));
  }

  deleteEmployee(id: number): Observable<void> {
    return this.http.delete<ApiResponse<null> | null>(this.apiUrl.url(`/employees/${id}`)).pipe(map(() => undefined));
  }
}
