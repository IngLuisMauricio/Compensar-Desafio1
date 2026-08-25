import { BasicDataRecord, BasicRecord, Workday } from '../domain/basic-data.models';
import { BasicDataRecordApi, BasicRecordApi, WorkdayApi } from './basic-data.dtos';

export function mapBasicRecordApi(response: BasicRecordApi): BasicRecord {
  return {
    id: response.id,
    name: response.name ?? ''
  };
}

export function mapWorkdayApi(response: WorkdayApi): Workday {
  return {
    id: response.id,
    start_hour: normalizeHour(response.start_hour),
    end_hour: normalizeHour(response.end_hour),
    work_days: response.work_days ?? ''
  };
}

export function mapBasicDataApi(response: BasicDataRecordApi): BasicDataRecord {
  return 'start_hour' in response || 'end_hour' in response || 'work_days' in response
    ? mapWorkdayApi(response)
    : mapBasicRecordApi(response);
}

export function mapBasicDataRequest(record: BasicDataRecord): BasicDataRecordApi {
  if ('start_hour' in record) {
    return {
      id: record.id,
      start_hour: record.start_hour,
      end_hour: record.end_hour,
      work_days: record.work_days
    };
  }

  return {
    id: record.id,
    name: record.name
  };
}

function normalizeHour(value: string | null | undefined): string {
  return (value ?? '').slice(0, 5);
}
