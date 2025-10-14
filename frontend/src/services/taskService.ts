import { api } from './api';
import { Task } from '../types/Task';

export const getTasks = () => api.get<Task[]>('/tasks');
export const getTasksByProject = (projectId: number) => api.get<Task[]>(`/tasks/project/${projectId}`);
export const getTasksByStatus = (status: string) => api.get<Task[]>(`/tasks/status/${status}`);
export const getTasksByProjectAndStatus = (projectId: number, status: string) => 
  api.get<Task[]>(`/tasks/project/${projectId}/status/${status}`);
export const getUpcomingDeadlines = (days: number = 7) => api.get<Task[]>(`/tasks/deadlines?days=${days}`);
export const getOverdueTasks = () => api.get<Task[]>('/tasks/overdue');
export const getTaskById = (id: number) => api.get<Task>(`/tasks/${id}`);
export const createTask = (task: Omit<Task, 'id' | 'createdAt' | 'updatedAt'>) => 
  api.post<Task>('/tasks', task);
export const updateTask = (id: number, task: Partial<Task>) => 
  api.put<Task>(`/tasks/${id}`, task);
export const moveTask = (id: number, status: string) => 
  api.put<Task>(`/tasks/${id}/move?status=${status}`);
export const deleteTask = (id: number) => api.delete(`/tasks/${id}`);
export const searchTasks = (query: string) => api.get<Task[]>(`/tasks/search?q=${query}`);
