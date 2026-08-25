import { Injectable, computed, signal } from '@angular/core';

const TOKEN_KEY = 'compensar_user_manager_token';

@Injectable({ providedIn: 'root' })
export class SessionService {
  private readonly token = signal<string | null>(localStorage.getItem(TOKEN_KEY));

  readonly isAuthenticated = computed(() => Boolean(this.token()));

  getToken(): string | null {
    return this.token();
  }

  saveToken(token: string): void {
    localStorage.setItem(TOKEN_KEY, token);
    this.token.set(token);
  }

  clear(): void {
    localStorage.removeItem(TOKEN_KEY);
    this.token.set(null);
  }
}
