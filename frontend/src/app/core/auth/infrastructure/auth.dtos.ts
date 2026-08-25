export interface LoginResultApi {
  readonly token?: string | null;
  readonly token_type?: string | null;
  readonly expires_in_minutes?: number | null;
}
