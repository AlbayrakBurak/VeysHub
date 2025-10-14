export interface Project {
  id: number;
  companyId: number;
  companyName?: string;
  name: string;
  description?: string;
  startDate?: string;
  endDate?: string;
  totalCost?: number;
  quotedPrice?: number;
  paymentMade?: number;
  agreedPrice?: number;
  proposalDocument?: string;
  status: 'PLANNING' | 'IN_PROGRESS' | 'TESTING' | 'COMPLETED' | 'CANCELLED';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  progressPercentage?: number;
  createdAt: string;
  updatedAt: string;
}
