import { TestBed } from '@angular/core/testing';

import { SessionService } from './session.service';

describe('SessionService', () => {
  let service: SessionService;

  beforeEach(() => {
    localStorage.clear();
    TestBed.configureTestingModule({});
    service = TestBed.inject(SessionService);
  });

  afterEach(() => localStorage.clear());

  it('stores and exposes the jwt token', () => {
    service.saveToken('abc');

    expect(service.getToken()).toBe('abc');
    expect(service.isAuthenticated()).toBe(true);
  });

  it('clears the jwt token', () => {
    service.saveToken('abc');
    service.clear();

    expect(service.getToken()).toBeNull();
    expect(service.isAuthenticated()).toBe(false);
  });
});
