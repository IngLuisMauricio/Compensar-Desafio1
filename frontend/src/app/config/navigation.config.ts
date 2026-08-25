export interface NavigationItem {
  readonly label: string;
  readonly route: string;
}

export interface NavigationSection {
  readonly label: string;
  readonly items: readonly NavigationItem[];
}

export const NAVIGATION_SECTIONS: readonly NavigationSection[] = [
  {
    label: 'Datos Basicos',
    items: [
      { label: 'Roles', route: '/datos-basicos/roles' },
      { label: 'Tipos de Documento', route: '/datos-basicos/document-types' },
      { label: 'Jornada Laboral', route: '/datos-basicos/workdays' },
      { label: 'Areas', route: '/datos-basicos/areas' }
    ]
  },
  {
    label: 'Usuarios',
    items: [
      { label: 'Usuarios', route: '/usuarios/users' },
      { label: 'Empleados', route: '/usuarios/employees' }
    ]
  }
];
