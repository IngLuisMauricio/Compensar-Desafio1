import { HttpClient } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { ApiUrlService } from '../../../shared/services/api-url.service';
import { UsersService } from './users.service';

describe('UsersService', () => {
  const http = {
    get: jest.fn(),
    post: jest.fn(),
    put: jest.fn(),
    delete: jest.fn()
  };
  const apiUrl = {
    url: (path: string) => `/api${path}`
  };

  beforeEach(() => {
    jest.clearAllMocks();
    TestBed.configureTestingModule({
      providers: [
        UsersService,
        { provide: HttpClient, useValue: http },
        { provide: ApiUrlService, useValue: apiUrl }
      ]
    });
  });

  it('performs user crud calls', (done) => {
    const user = {
      document: 1001,
      first_name: 'Mauro',
      last_name: 'Perez',
      phone: 300123456,
      email: 'mauro@example.com',
      address: 'Bogota',
      id_document_type: 1,
      id_role: 1
    };
    const service = TestBed.inject(UsersService);
    http.get.mockReturnValue(of({ data: [user] }));
    http.post.mockReturnValue(of({ data: user }));
    http.put.mockReturnValue(of({ data: user }));
    http.delete.mockReturnValue(of({ data: null }));

    service.listUsers().subscribe(() => {
      expect(http.get).toHaveBeenCalledWith('/api/users');
      service.createUser(user).subscribe(() => {
        expect(http.post).toHaveBeenCalledWith('/api/users', user);
        service.updateUser(1001, user).subscribe(() => {
          expect(http.put).toHaveBeenCalledWith('/api/users/1001', user);
          service.deleteUser(1001).subscribe(() => {
            expect(http.delete).toHaveBeenCalledWith('/api/users/1001');
            done();
          });
        });
      });
    });
  });

  it('performs employee crud calls', (done) => {
    const employee = { id: 1, id_user: 1001, id_area: 1, id_workday: 1 };
    const service = TestBed.inject(UsersService);
    http.get.mockReturnValue(of({ data: [employee] }));
    http.post.mockReturnValue(of({ data: employee }));
    http.put.mockReturnValue(of({ data: employee }));
    http.delete.mockReturnValue(of({ data: null }));

    service.listEmployees().subscribe(() => {
      expect(http.get).toHaveBeenCalledWith('/api/employees');
      service.createEmployee(employee).subscribe(() => {
        expect(http.post).toHaveBeenCalledWith('/api/employees', employee);
        service.updateEmployee(1, employee).subscribe(() => {
          expect(http.put).toHaveBeenCalledWith('/api/employees/1', employee);
          service.deleteEmployee(1).subscribe(() => {
            expect(http.delete).toHaveBeenCalledWith('/api/employees/1');
            done();
          });
        });
      });
    });
  });
});
