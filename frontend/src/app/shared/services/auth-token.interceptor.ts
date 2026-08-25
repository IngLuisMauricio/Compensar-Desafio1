import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';

import { SessionService } from './session.service';

export const authTokenInterceptor: HttpInterceptorFn = (request, next) => {
  if (isPublicRequest(request.url)) {
    return next(request);
  }

  const token = inject(SessionService).getToken();
  if (!token) {
    return next(request);
  }
  return next(
    request.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    })
  );
};

function isPublicRequest(url: string): boolean {
  const normalizedUrl = url.split('?')[0];
  return normalizedUrl.endsWith('/api/auth/login') || normalizedUrl.endsWith('/auth/login');
}
