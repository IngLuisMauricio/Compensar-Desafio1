import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map, tap } from 'rxjs';

import { ApiResponse, unwrapData } from '../../../shared/models/api-response';
import { ApiUrlService } from '../../../shared/services/api-url.service';
import { SessionService } from '../../../shared/services/session.service';
import { LoginCredentials, LoginResult } from '../domain/auth.models';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = inject(ApiUrlService);
  private readonly session = inject(SessionService);

  login(credentials: LoginCredentials): Observable<LoginResult> {
    return this.http.post<ApiResponse<LoginResult> | LoginResult>(this.apiUrl.url('/auth/login'), credentials).pipe(
      map((response) => unwrapData(response)),
      tap((result) => this.session.saveToken(result.token))
    );
  }

  logout(): Observable<void> {
    return this.http.post<void>(this.apiUrl.url('/auth/logout'), {}).pipe(tap(() => this.session.clear()));
  }
}
