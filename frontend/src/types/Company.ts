export interface Company {
  id: number;
  name: string;
  contactPerson?: string;
  email?: string;
  phone?: string;
  address?: string;
  website?: string;
  taxNumber?: string;
  notes?: string;
  status: 'ACTIVE' | 'INACTIVE' | 'POTENTIAL';
  createdAt: string;
  updatedAt: string;
}
