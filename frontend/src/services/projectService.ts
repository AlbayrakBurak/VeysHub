import { api } from './api';
import { Project } from '../types/Project';

export const getProjects = () => api.get<Project[]>('/projects');
export const getProjectsByCompany = (companyId: number) => api.get<Project[]>(`/projects/company/${companyId}`);
export const getProjectsByStatus = (status: string) => api.get<Project[]>(`/projects/status/${status}`);
export const getActiveProjects = () => api.get<Project[]>('/projects/active');
export const getOverdueProjects = () => api.get<Project[]>('/projects/overdue');
export const getProjectById = (id: number) => api.get<Project>(`/projects/${id}`);
export const createProject = (project: Omit<Project, 'id' | 'createdAt' | 'updatedAt'>) => 
  api.post<Project>('/projects', project);
export const updateProject = (id: number, project: Partial<Project>) => 
  api.put<Project>(`/projects/${id}`, project);
export const deleteProject = (id: number) => api.delete(`/projects/${id}`);
export const searchProjects = (query: string) => api.get<Project[]>(`/projects/search?q=${query}`);
