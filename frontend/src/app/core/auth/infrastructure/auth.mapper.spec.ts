import { mapLoginResultApi } from './auth.mapper';

describe('auth mapper', () => {
  it('maps complete login responses', () => {
    expect(
      mapLoginResultApi({
        token: 'jwt-token',
        token_type: 'Bearer',
        expires_in_minutes: 120
      })
    ).toEqual({
      token: 'jwt-token',
      token_type: 'Bearer',
      expires_in_minutes: 120
    });
  });

  it('normalizes nullable login responses', () => {
    expect(
      mapLoginResultApi({
        token: null,
        token_type: null,
        expires_in_minutes: null
      })
    ).toEqual({
      token: '',
      token_type: 'Bearer',
      expires_in_minutes: 0
    });
  });
});
