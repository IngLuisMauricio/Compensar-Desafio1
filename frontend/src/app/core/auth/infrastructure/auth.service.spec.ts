import { HttpClient } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { ApiUrlService } from '../../../shared/services/api-url.service';
import { SessionService } from '../../../shared/services/session.service';
import { AuthService } from './auth.service';

describe('AuthService', () => {
  const http = {
    post: jest.fn()
  };
  const apiUrl = {
    url: (path: string) => `/api${path}`
  };
  const session = {
    saveToken: jest.fn(),
    clear: jest.fn()
  };

  beforeEach(() => {
    jest.clearAllMocks();
    TestBed.configureTestingModule({
      providers: [
        AuthService,
        { provide: HttpClient, useValue: http },
        { provide: ApiUrlService, useValue: apiUrl },
        { provide: SessionService, useValue: session }
      ]
    });
  });

  it('logs in and stores token', (done) => {
    http.post.mockReturnValue(of({ data: { token: 'jwt', token_type: 'Bearer', expires_in_minutes: null } }));

    TestBed.inject(AuthService).login({ username: 'mauro', password: 'Password123' }).subscribe((result) => {
      expect(http.post).toHaveBeenCalledWith('/api/auth/login', { username: 'mauro', password: 'Password123' });
      expect(session.saveToken).toHaveBeenCalledWith('jwt');
      expect(result.token).toBe('jwt');
      expect(result.expires_in_minutes).toBe(0);
      done();
    });
  });

  it('logs out and clears session', (done) => {
    http.post.mockReturnValue(of(undefined));

    TestBed.inject(AuthService).logout().subscribe(() => {
      expect(http.post).toHaveBeenCalledWith('/api/auth/logout', {});
      expect(session.clear).toHaveBeenCalled();
      done();
    });
  });
});
