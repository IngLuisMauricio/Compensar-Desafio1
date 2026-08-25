import { mapEmployeeApi, mapEmployeeRequest, mapUserApi, mapUserRequest } from './users.mapper';

describe('users mapper', () => {
  it('maps complete users and employees', () => {
    const user = {
      document: 1001,
      first_name: 'Ana',
      last_name: 'Perez',
      phone: 300100200,
      email: 'ana@example.com',
      address: 'Calle 1',
      id_document_type: 1,
      id_role: 2
    };
    const employee = { id: 3, id_user: 1001, id_area: 4, id_workday: 5 };

    expect(mapUserApi(user)).toEqual(user);
    expect(mapUserRequest(user)).toEqual(user);
    expect(mapEmployeeApi(employee)).toEqual(employee);
    expect(mapEmployeeRequest(employee)).toEqual(employee);
  });

  it('normalizes nullable API values', () => {
    expect(
      mapUserApi({
        document: null,
        first_name: null,
        last_name: null,
        phone: null,
        email: null,
        address: null,
        id_document_type: null,
        id_role: null
      })
    ).toEqual({
      document: 0,
      first_name: '',
      last_name: '',
      phone: 0,
      email: '',
      address: '',
      id_document_type: 0,
      id_role: 0
    });

    expect(
      mapEmployeeApi({
        id: null,
        id_user: null,
        id_area: null,
        id_workday: null
      })
    ).toEqual({
      id: undefined,
      id_user: 0,
      id_area: 0,
      id_workday: 0
    });
  });
});
