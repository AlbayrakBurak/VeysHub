import { api } from './api';
import { DashboardStats } from '../types/DashboardStats';

export const getDashboardStats = (dateRange?: { startDate: string; endDate: string }) => {
  if (dateRange) {
    return api.get<DashboardStats>(`/dashboard/stats?startDate=${dateRange.startDate}&endDate=${dateRange.endDate}`);
  }
  return api.get<DashboardStats>('/dashboard/stats');
};
