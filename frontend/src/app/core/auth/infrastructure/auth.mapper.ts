import { LoginResult } from '../domain/auth.models';
import { LoginResultApi } from './auth.dtos';

export function mapLoginResultApi(response: LoginResultApi): LoginResult {
  return {
    token: response.token ?? '',
    token_type: response.token_type ?? 'Bearer',
    expires_in_minutes: response.expires_in_minutes ?? 0
  };
}
