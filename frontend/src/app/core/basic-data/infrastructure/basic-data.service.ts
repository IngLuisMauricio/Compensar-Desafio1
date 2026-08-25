import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';

import { ApiResponse, unwrapData } from '../../../shared/models/api-response';
import { ApiUrlService } from '../../../shared/services/api-url.service';
import { BASIC_DATA_CONFIGS, BasicDataEntity, BasicDataRecord, BasicRecord, Workday } from '../domain/basic-data.models';

@Injectable({ providedIn: 'root' })
export class BasicDataService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = inject(ApiUrlService);

  list<T extends BasicDataRecord>(entity: BasicDataEntity): Observable<T[]> {
    return this.http
      .get<ApiResponse<T[]> | T[]>(this.apiUrl.url(BASIC_DATA_CONFIGS[entity].endpoint))
      .pipe(map((response) => unwrapData(response)));
  }

  create<T extends BasicDataRecord>(entity: BasicDataEntity, payload: T): Observable<T> {
    return this.http
      .post<ApiResponse<T> | T>(this.apiUrl.url(BASIC_DATA_CONFIGS[entity].endpoint), payload)
      .pipe(map((response) => unwrapData(response)));
  }

  update<T extends BasicDataRecord>(entity: BasicDataEntity, id: number, payload: T): Observable<T> {
    return this.http
      .put<ApiResponse<T> | T>(this.apiUrl.url(`${BASIC_DATA_CONFIGS[entity].endpoint}/${id}`), payload)
      .pipe(map((response) => unwrapData(response)));
  }

  remove(entity: BasicDataEntity, id: number): Observable<void> {
    return this.http
      .delete<ApiResponse<null> | null>(this.apiUrl.url(`${BASIC_DATA_CONFIGS[entity].endpoint}/${id}`))
      .pipe(map(() => undefined));
  }

  listOptions(entity: Exclude<BasicDataEntity, 'workdays'>): Observable<BasicRecord[]> {
    return this.list<BasicRecord>(entity);
  }

  listWorkdays(): Observable<Workday[]> {
    return this.list<Workday>('workdays');
  }
}
