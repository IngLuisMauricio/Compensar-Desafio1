import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { LoginCredentials, LoginResult } from '../domain/auth.models';
import { AuthService } from '../infrastructure/auth.service';

@Injectable({ providedIn: 'root' })
export class AuthFacade {
  private readonly service = inject(AuthService);

  login(credentials: LoginCredentials): Observable<LoginResult> {
    return this.service.login(credentials);
  }

  logout(): Observable<void> {
    return this.service.logout();
  }
}
