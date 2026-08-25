export interface LoginCredentials {
  readonly username: string;
  readonly password: string;
}

export interface LoginResult {
  readonly token: string;
  readonly token_type?: string;
  readonly expires_in_minutes?: number;
}
