import { ApiUrlService } from './api-url.service';

describe('ApiUrlService', () => {
  it('builds urls from configured backend base url', () => {
    const service = new ApiUrlService();

    expect(service.url('/auth/login')).toContain('/api/auth/login');
    expect(service.url('users')).toContain('/api/users');
  });
});
