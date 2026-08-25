import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { BasicDataEntity, BasicDataRecord, BasicRecord, Workday } from '../domain/basic-data.models';
import { BasicDataService } from '../infrastructure/basic-data.service';

@Injectable({ providedIn: 'root' })
export class BasicDataFacade {
  private readonly service = inject(BasicDataService);

  list<T extends BasicDataRecord>(entity: BasicDataEntity): Observable<T[]> {
    return this.service.list<T>(entity);
  }

  create<T extends BasicDataRecord>(entity: BasicDataEntity, payload: T): Observable<T> {
    return this.service.create<T>(entity, payload);
  }

  update<T extends BasicDataRecord>(entity: BasicDataEntity, id: number, payload: T): Observable<T> {
    return this.service.update<T>(entity, id, payload);
  }

  remove(entity: BasicDataEntity, id: number): Observable<void> {
    return this.service.remove(entity, id);
  }

  listOptions(entity: Exclude<BasicDataEntity, 'workdays'>): Observable<BasicRecord[]> {
    return this.service.listOptions(entity);
  }

  listWorkdays(): Observable<Workday[]> {
    return this.service.listWorkdays();
  }
}
