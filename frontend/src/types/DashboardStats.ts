import { Project } from './Project';
import { Task } from './Task';

export interface MonthlyRevenueData {
  month: string;
  revenue: number;
}

export interface MonthlyProjectCountData {
  month: string;
  count: number;
}

export interface DashboardStats {
  totalCompanies: number;
  activeCompanies: number;
  totalProjects: number;
  activeProjects: number;
  completedProjects: number;
  totalTasks: number;
  completedTasks: number;
  pendingTasks: number;
  totalCost: number;
  totalRevenue: number;
  netProfit: number;
  pendingPayment: number;
  
  // Breakdown fields for detailed display
  totalPaymentMade: number;
  totalAgreedPrice: number;
  monthlyRevenue: number;
  yearlyRevenue: number;
  totalExpenses: number;
  monthlyExpenses: number;
  monthlyRevenueData: MonthlyRevenueData[];
  monthlyProjectCountData?: MonthlyProjectCountData[];
  recentProjects: Project[];
  upcomingDeadlines: Task[];
  overdueTasks: Task[];
}
