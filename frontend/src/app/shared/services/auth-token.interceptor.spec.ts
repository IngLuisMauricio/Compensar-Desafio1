import { HttpEvent, HttpHandlerFn, HttpRequest, HttpResponse } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { Observable, of } from 'rxjs';

import { authTokenInterceptor } from './auth-token.interceptor';
import { SessionService } from './session.service';

describe('authTokenInterceptor', () => {
  const sessionService = {
    getToken: jest.fn()
  };

  beforeEach(() => {
    sessionService.getToken.mockReturnValue('stale-token');
    TestBed.configureTestingModule({
      providers: [{ provide: SessionService, useValue: sessionService }]
    });
  });

  it('does not attach authorization header to login requests', () => {
    let handledRequest: HttpRequest<unknown> | undefined;
    const request = new HttpRequest('POST', '/api/auth/login', {});
    const next: HttpHandlerFn = (currentRequest): Observable<HttpEvent<unknown>> => {
      handledRequest = currentRequest;
      return of(new HttpResponse({ status: 200 }));
    };

    TestBed.runInInjectionContext(() => {
      authTokenInterceptor(request, next).subscribe();
    });

    expect(handledRequest?.headers.has('Authorization')).toBe(false);
  });

  it('attaches authorization header to authenticated private requests', () => {
    let handledRequest: HttpRequest<unknown> | undefined;
    const request = new HttpRequest('GET', '/api/users');
    const next: HttpHandlerFn = (currentRequest): Observable<HttpEvent<unknown>> => {
      handledRequest = currentRequest;
      return of(new HttpResponse({ status: 200 }));
    };

    TestBed.runInInjectionContext(() => {
      authTokenInterceptor(request, next).subscribe();
    });

    expect(handledRequest?.headers.get('Authorization')).toBe('Bearer stale-token');
  });
});
