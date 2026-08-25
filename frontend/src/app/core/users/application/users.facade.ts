import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { Employee, User } from '../domain/users.models';
import { UsersService } from '../infrastructure/users.service';

@Injectable({ providedIn: 'root' })
export class UsersFacade {
  private readonly service = inject(UsersService);

  listUsers(): Observable<User[]> {
    return this.service.listUsers();
  }

  createUser(payload: User): Observable<User> {
    return this.service.createUser(payload);
  }

  updateUser(document: number, payload: User): Observable<User> {
    return this.service.updateUser(document, payload);
  }

  deleteUser(document: number): Observable<void> {
    return this.service.deleteUser(document);
  }

  listEmployees(): Observable<Employee[]> {
    return this.service.listEmployees();
  }

  createEmployee(payload: Employee): Observable<Employee> {
    return this.service.createEmployee(payload);
  }

  updateEmployee(id: number, payload: Employee): Observable<Employee> {
    return this.service.updateEmployee(id, payload);
  }

  deleteEmployee(id: number): Observable<void> {
    return this.service.deleteEmployee(id);
  }
}
