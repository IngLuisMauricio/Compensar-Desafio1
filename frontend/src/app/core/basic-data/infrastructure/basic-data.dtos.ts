export interface BasicRecordApi {
  readonly id?: number;
  readonly name?: string | null;
}

export interface WorkdayApi {
  readonly id?: number;
  readonly start_hour?: string | null;
  readonly end_hour?: string | null;
  readonly work_days?: string | null;
}

export type BasicDataRecordApi = BasicRecordApi | WorkdayApi;
