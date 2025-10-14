import { api } from './api';
import { Company } from '../types/Company';

export const getCompanies = () => api.get<Company[]>('/companies');
export const getActiveCompanies = () => api.get<Company[]>('/companies/active');
export const getCompaniesByStatus = (status: string) => api.get<Company[]>(`/companies/status/${status}`);
export const getCompanyById = (id: number) => api.get<Company>(`/companies/${id}`);
export const createCompany = (company: Omit<Company, 'id' | 'createdAt' | 'updatedAt'>) => 
  api.post<Company>('/companies', company);
export const updateCompany = (id: number, company: Partial<Company>) => 
  api.put<Company>(`/companies/${id}`, company);
export const deleteCompany = (id: number) => api.delete(`/companies/${id}`);
export const searchCompanies = (query: string) => api.get<Company[]>(`/companies/search?q=${query}`);
