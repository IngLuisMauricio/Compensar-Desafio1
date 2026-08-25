export interface ApiResponse<T> {
  readonly data: T;
  readonly date?: string;
}

export function unwrapData<T>(response: ApiResponse<T> | T): T {
  if (response && typeof response === 'object' && 'data' in response) {
    return (response as ApiResponse<T>).data;
  }

  return response as T;
}
