import { HttpClient } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { ApiUrlService } from '../../../shared/services/api-url.service';
import { BasicDataService } from './basic-data.service';

describe('BasicDataService', () => {
  const http = {
    get: jest.fn(),
    post: jest.fn(),
    put: jest.fn(),
    delete: jest.fn()
  };
  const apiUrl = {
    url: (path: string) => `/api${path}`
  };

  beforeEach(() => {
    jest.clearAllMocks();
    TestBed.configureTestingModule({
      providers: [
        BasicDataService,
        { provide: HttpClient, useValue: http },
        { provide: ApiUrlService, useValue: apiUrl }
      ]
    });
  });

  it('lists records from basic-tables endpoint', (done) => {
    http.get.mockReturnValue(of({ data: [{ id: 1, name: 'Admin' }] }));

    TestBed.inject(BasicDataService).listOptions('roles').subscribe((result) => {
      expect(http.get).toHaveBeenCalledWith('/api/basic-tables/roles');
      expect(result).toEqual([{ id: 1, name: 'Admin' }]);
      done();
    });
  });

  it('creates and updates workdays', (done) => {
    const service = TestBed.inject(BasicDataService);
    http.post.mockReturnValue(of({ data: { id: 1, start_hour: '08:00', end_hour: '17:00', work_days: 'MON,FRI' } }));
    http.put.mockReturnValue(of({ data: { id: 1, start_hour: '09:00', end_hour: '18:00', work_days: 'TUE,THU' } }));

    service.create('workdays', { start_hour: '08:00', end_hour: '17:00', work_days: 'MON,FRI' }).subscribe(() => {
      expect(http.post).toHaveBeenCalledWith('/api/basic-tables/workdays', {
        start_hour: '08:00',
        end_hour: '17:00',
        work_days: 'MON,FRI'
      });
      service.update('workdays', 1, { start_hour: '09:00', end_hour: '18:00', work_days: 'TUE,THU' }).subscribe((result) => {
        expect(http.put).toHaveBeenCalledWith('/api/basic-tables/workdays/1', {
          start_hour: '09:00',
          end_hour: '18:00',
          work_days: 'TUE,THU'
        });
        expect(result.start_hour).toBe('09:00');
        expect(result.work_days).toBe('TUE,THU');
        done();
      });
    });
  });

  it('normalizes nullable api values through mappers', (done) => {
    http.get.mockReturnValue(of({ data: [{ id: 1, start_hour: '08:00:00', end_hour: null, work_days: null }] }));

    TestBed.inject(BasicDataService).listWorkdays().subscribe((result) => {
      expect(result).toEqual([{ id: 1, start_hour: '08:00', end_hour: '', work_days: '' }]);
      done();
    });
  });

  it('deletes a record', (done) => {
    http.delete.mockReturnValue(of({ data: null }));

    TestBed.inject(BasicDataService).remove('areas', 2).subscribe(() => {
      expect(http.delete).toHaveBeenCalledWith('/api/basic-tables/areas/2');
      done();
    });
  });
});
