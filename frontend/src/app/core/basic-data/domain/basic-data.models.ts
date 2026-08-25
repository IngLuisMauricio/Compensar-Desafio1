export type BasicDataEntity = 'roles' | 'document-types' | 'workdays' | 'areas';

export interface BasicRecord {
  readonly id?: number;
  readonly name: string;
}

export interface Workday {
  readonly id?: number;
  readonly start_hour: string;
  readonly end_hour: string;
  readonly work_days: string;
}

export type BasicDataRecord = BasicRecord | Workday;

export interface BasicDataConfig {
  readonly entity: BasicDataEntity;
  readonly title: string;
  readonly endpoint: string;
  readonly isWorkday: boolean;
}

export const BASIC_DATA_CONFIGS: Record<BasicDataEntity, BasicDataConfig> = {
  roles: {
    entity: 'roles',
    title: 'Roles',
    endpoint: '/basic-tables/roles',
    isWorkday: false
  },
  'document-types': {
    entity: 'document-types',
    title: 'Tipos de Documento',
    endpoint: '/basic-tables/document-types',
    isWorkday: false
  },
  workdays: {
    entity: 'workdays',
    title: 'Jornada Laboral',
    endpoint: '/basic-tables/workdays',
    isWorkday: true
  },
  areas: {
    entity: 'areas',
    title: 'Areas',
    endpoint: '/basic-tables/areas',
    isWorkday: false
  }
};
