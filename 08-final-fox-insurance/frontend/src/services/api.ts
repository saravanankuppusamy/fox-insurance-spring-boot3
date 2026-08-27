import type { Customer, CustomerInput, Policy, PolicyInput } from '../types/models';

let credentials = { username: 'agent', password: 'agent123' };

export function setCredentials(username: string, password: string) {
  credentials = { username, password };
}

function authHeader() {
  return `Basic ${btoa(`${credentials.username}:${credentials.password}`)}`;
}

async function request<T>(url: string, options: RequestInit = {}): Promise<T> {
  const response = await fetch(url, {
    ...options,
    headers: {
      'Content-Type': 'application/json',
      Authorization: authHeader(),
      ...(options.headers ?? {})
    }
  });

  if (!response.ok) {
    const text = await response.text();
    throw new Error(text || `Request failed: ${response.status} ${response.statusText}`);
  }

  if (response.status === 204) return undefined as T;
  return response.json() as Promise<T>;
}

export const customerApi = {
  list: () => request<Customer[]>('/api/customers'),
  create: (input: CustomerInput) => request<Customer>('/api/customers', { method: 'POST', body: JSON.stringify(input) }),
  update: (id: number, input: CustomerInput) => request<Customer>(`/api/customers/${id}`, { method: 'PUT', body: JSON.stringify(input) }),
  remove: (id: number) => request<void>(`/api/customers/${id}`, { method: 'DELETE' })
};

export const policyApi = {
  list: () => request<Policy[]>('/api/policies'),
  create: (input: PolicyInput) => request<Policy>('/api/policies', { method: 'POST', body: JSON.stringify(input) }),
  update: (id: number, input: PolicyInput) => request<Policy>(`/api/policies/${id}`, { method: 'PUT', body: JSON.stringify(input) }),
  remove: (id: number) => request<void>(`/api/policies/${id}`, { method: 'DELETE' })
};
