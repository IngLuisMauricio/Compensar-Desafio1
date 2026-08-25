import { mapBasicDataApi, mapBasicDataRequest, mapBasicRecordApi, mapWorkdayApi } from './basic-data.mapper';

describe('basic data mapper', () => {
  it('maps basic records and nullable names', () => {
    expect(mapBasicRecordApi({ id: 1, name: 'Area' })).toEqual({ id: 1, name: 'Area' });
    expect(mapBasicRecordApi({ id: 2, name: null })).toEqual({ id: 2, name: '' });
  });

  it('maps workdays and normalizes hour precision', () => {
    expect(mapWorkdayApi({ id: 1, start_hour: '08:00:00', end_hour: '17:30:00', work_days: 'MON,FRI' })).toEqual({
      id: 1,
      start_hour: '08:00',
      end_hour: '17:30',
      work_days: 'MON,FRI'
    });
    expect(mapWorkdayApi({ id: 2, start_hour: null, end_hour: undefined })).toEqual({
      id: 2,
      start_hour: '',
      end_hour: '',
      work_days: ''
    });
  });

  it('detects API record shape and maps requests', () => {
    expect(mapBasicDataApi({ id: 1, name: 'Rol' })).toEqual({ id: 1, name: 'Rol' });
    expect(mapBasicDataApi({ id: 2, start_hour: '09:00:00', end_hour: '18:00:00', work_days: 'TUE,THU' })).toEqual({
      id: 2,
      start_hour: '09:00',
      end_hour: '18:00',
      work_days: 'TUE,THU'
    });
    expect(mapBasicDataRequest({ id: 1, name: 'CC' })).toEqual({ id: 1, name: 'CC' });
    expect(mapBasicDataRequest({ id: 2, start_hour: '08:00', end_hour: '12:00', work_days: 'SUN' })).toEqual({
      id: 2,
      start_hour: '08:00',
      end_hour: '12:00',
      work_days: 'SUN'
    });
  });
});
