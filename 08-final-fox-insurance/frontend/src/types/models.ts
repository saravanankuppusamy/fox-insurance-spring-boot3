export type Status = 'ACTIVE' | 'INACTIVE';
export type ProductType = 'AUTO' | 'HOME' | 'TRAVEL' | 'HEALTH';

export interface Customer {
  id: number;
  firstName: string;
  lastName: string;
  email: string;
  phone: string;
  status: Status;
  fullName?: string;
}

export interface CustomerInput {
  firstName: string;
  lastName: string;
  email: string;
  phone: string;
  status: Status;
}

export interface Policy {
  id: number;
  customerName: string;
  productType: ProductType;
  coverageAmount: number;
  premium: number;
  status: Status;
}

export interface PolicyInput {
  customerName: string;
  productType: ProductType;
  coverageAmount: number;
  premium: number;
  status: Status;
}
