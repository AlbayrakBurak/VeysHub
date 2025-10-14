export interface Task {
  id: number;
  projectId: number;
  projectName?: string;
  companyId?: number;
  title: string;
  description?: string;
  status: 'TODO' | 'IN_PROGRESS' | 'TESTING' | 'DONE';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  totalCost?: number;
  quotedPrice?: number;
  paymentMade?: number;
  assignee?: string;
  startDate?: string;
  dueDate?: string;
  position?: number;
  createdAt: string;
  updatedAt: string;
}
