import { unwrapData } from './api-response';

describe('unwrapData', () => {
  it('returns response data when backend wraps the payload', () => {
    expect(unwrapData({ data: { id: 1 }, date: '2026-08-24' })).toEqual({ id: 1 });
  });

  it('returns raw payload when no wrapper exists', () => {
    expect(unwrapData([{ id: 1 }])).toEqual([{ id: 1 }]);
  });
});
