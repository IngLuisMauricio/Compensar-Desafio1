import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';

import { ApiResponse, unwrapData } from '../../../shared/models/api-response';
import { ApiUrlService } from '../../../shared/services/api-url.service';
import { BASIC_DATA_CONFIGS, BasicDataEntity, BasicDataRecord, BasicRecord, Workday } from '../domain/basic-data.models';
import { BasicDataRecordApi, BasicRecordApi } from './basic-data.dtos';
import { mapBasicDataApi, mapBasicDataRequest, mapBasicRecordApi, mapWorkdayApi } from './basic-data.mapper';

@Injectable({ providedIn: 'root' })
export class BasicDataService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = inject(ApiUrlService);

  list<T extends BasicDataRecord>(entity: BasicDataEntity): Observable<T[]> {
    return this.http
      .get<ApiResponse<BasicDataRecordApi[]> | BasicDataRecordApi[]>(this.apiUrl.url(BASIC_DATA_CONFIGS[entity].endpoint))
      .pipe(map((response) => unwrapData(response).map(mapBasicDataApi) as T[]));
  }

  create<T extends BasicDataRecord>(entity: BasicDataEntity, payload: T): Observable<T> {
    return this.http
      .post<ApiResponse<BasicDataRecordApi> | BasicDataRecordApi>(
        this.apiUrl.url(BASIC_DATA_CONFIGS[entity].endpoint),
        mapBasicDataRequest(payload)
      )
      .pipe(map((response) => mapBasicDataApi(unwrapData(response)) as T));
  }

  update<T extends BasicDataRecord>(entity: BasicDataEntity, id: number, payload: T): Observable<T> {
    return this.http
      .put<ApiResponse<BasicDataRecordApi> | BasicDataRecordApi>(
        this.apiUrl.url(`${BASIC_DATA_CONFIGS[entity].endpoint}/${id}`),
        mapBasicDataRequest(payload)
      )
      .pipe(map((response) => mapBasicDataApi(unwrapData(response)) as T));
  }

  remove(entity: BasicDataEntity, id: number): Observable<void> {
    return this.http
      .delete<ApiResponse<null> | null>(this.apiUrl.url(`${BASIC_DATA_CONFIGS[entity].endpoint}/${id}`))
      .pipe(map(() => undefined));
  }

  listOptions(entity: Exclude<BasicDataEntity, 'workdays'>): Observable<BasicRecord[]> {
    return this.http
      .get<ApiResponse<BasicRecordApi[]> | BasicRecordApi[]>(this.apiUrl.url(BASIC_DATA_CONFIGS[entity].endpoint))
      .pipe(map((response) => unwrapData(response).map(mapBasicRecordApi)));
  }

  listWorkdays(): Observable<Workday[]> {
    return this.http
      .get<ApiResponse<BasicDataRecordApi[]> | BasicDataRecordApi[]>(this.apiUrl.url(BASIC_DATA_CONFIGS.workdays.endpoint))
      .pipe(map((response) => unwrapData(response).map(mapWorkdayApi)));
  }
}
