import React, { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { useNavigate } from 'react-router-dom';
import { AppDispatch, RootState } from '../store/store';
import { fetchDashboardStats } from '../store/slices/dashboardSlice';
import StatsCard from '../components/Dashboard/StatsCard';
import RecentProjects from '../components/Dashboard/RecentProjects';
import UpcomingDeadlines from '../components/Dashboard/UpcomingDeadlines';
import FinancialPieChart from '../components/Dashboard/RevenueChart';
import ProjectCountChart from '../components/Dashboard/ProjectCountChart';
import { formatTurkishCurrency, formatTurkishCurrencyNegative } from '../utils/formatters';
import {
  BuildingOfficeIcon,
  FolderIcon,
  ClipboardDocumentListIcon,
  CurrencyDollarIcon,
  CheckCircleIcon,
  ExclamationTriangleIcon,
} from '@heroicons/react/24/outline';

const Dashboard: React.FC = () => {
  const dispatch = useDispatch<AppDispatch>();
  const navigate = useNavigate();
  const { stats, loading, error } = useSelector((state: RootState) => state.dashboard);

  useEffect(() => {
    dispatch(fetchDashboardStats());
  }, [dispatch]);

  if (loading) {
    return (
      <div className="flex items-center justify-center h-64">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="bg-red-50 border border-red-200 rounded-md p-4">
        <div className="flex">
          <div className="ml-3">
            <h3 className="text-sm font-medium text-red-800">Error</h3>
            <div className="mt-2 text-sm text-red-700">{error}</div>
          </div>
        </div>
      </div>
    );
  }

  // Financial Cards (Left Side)
  const financialCards = [
    {
      name: 'Total Cost',
      value: formatTurkishCurrencyNegative(stats?.totalCost || 0),
      icon: CurrencyDollarIcon,
      color: 'bg-red-500',
    },
    {
      name: 'Total Revenue',
      value: formatTurkishCurrency(stats?.totalRevenue || 0),
      icon: CurrencyDollarIcon,
      color: 'bg-green-500',
    },
    {
      name: 'Net Profit',
      value: formatTurkishCurrency(stats?.netProfit || 0),
      icon: CurrencyDollarIcon,
      color: 'bg-emerald-500',
    },
    {
      name: 'Expected Payment',
      value: formatTurkishCurrency(stats?.pendingPayment || 0),
      icon: CurrencyDollarIcon,
      color: 'bg-blue-500',
    },
  ];

  // Project Cards (Right Side)
  const projectCards = [
    {
      name: 'Total Companies',
      value: stats?.totalCompanies || 0,
      icon: BuildingOfficeIcon,
      color: 'bg-blue-500',
    },
    {
      name: 'Active Projects',
      value: stats?.activeProjects || 0,
      icon: FolderIcon,
      color: 'bg-green-500',
    },
    {
      name: 'Completed Projects',
      value: stats?.completedProjects || 0,
      icon: CheckCircleIcon,
      color: 'bg-emerald-500',
    },
    {
      name: 'Total Tasks',
      value: stats?.totalTasks || 0,
      icon: ClipboardDocumentListIcon,
      color: 'bg-yellow-500',
    },
    {
      name: 'Monthly Revenue',
      value: formatTurkishCurrency(stats?.monthlyRevenue || 0),
      icon: CurrencyDollarIcon,
      color: 'bg-purple-500',
    },
    {
      name: 'Overdue Tasks',
      value: stats?.overdueTasks?.length || 0,
      icon: ExclamationTriangleIcon,
      color: 'bg-red-500',
    },
  ];


  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between">
        <div>
          <h1 className="text-2xl font-bold text-white">Dashboard</h1>
          <p className="mt-1 text-sm text-slate-400">
            Welcome to VeysHub - Your freelancer management panel
          </p>
        </div>
        
        {/* Quick Actions Icons */}
        <div className="flex items-center space-x-3 mt-4 sm:mt-0">
          <button 
            onClick={() => navigate('/companies')}
            className="p-3 rounded-lg border border-slate-600 bg-slate-700 text-white hover:bg-slate-600 hover:border-blue-500 transition-all duration-200 group"
            title="Add Company"
          >
            <BuildingOfficeIcon className="h-6 w-6 text-blue-400 group-hover:text-blue-300" />
          </button>
          <button 
            onClick={() => navigate('/projects')}
            className="p-3 rounded-lg border border-slate-600 bg-slate-700 text-white hover:bg-slate-600 hover:border-green-500 transition-all duration-200 group"
            title="Add Project"
          >
            <FolderIcon className="h-6 w-6 text-green-400 group-hover:text-green-300" />
          </button>
          <button 
            onClick={() => navigate('/kanban')}
            className="p-3 rounded-lg border border-slate-600 bg-slate-700 text-white hover:bg-slate-600 hover:border-yellow-500 transition-all duration-200 group"
            title="Add Task"
          >
            <ClipboardDocumentListIcon className="h-6 w-6 text-yellow-400 group-hover:text-yellow-300" />
          </button>
          <button 
            onClick={() => navigate('/projects')}
            className="p-3 rounded-lg border border-slate-600 bg-slate-700 text-white hover:bg-slate-600 hover:border-purple-500 transition-all duration-200 group"
            title="Add Payment"
          >
            <CurrencyDollarIcon className="h-6 w-6 text-purple-400 group-hover:text-purple-300" />
          </button>
        </div>
      </div>

      {/* Stats Cards - Two Column Layout */}
      <div className="grid grid-cols-1 gap-6 lg:grid-cols-2">
        {/* Financial Cards - Left Side */}
        <div className="space-y-4">
          <h3 className="text-lg font-semibold text-white mb-4">💰 Financial Overview</h3>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
            {financialCards.map((stat) => (
              <StatsCard key={stat.name} {...stat} />
            ))}
          </div>
        </div>

        {/* Project Cards - Right Side */}
        <div className="space-y-4">
          <h3 className="text-lg font-semibold text-white mb-4">📊 Project Overview</h3>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
            {projectCards.map((stat) => (
              <StatsCard key={stat.name} {...stat} />
            ))}
          </div>
        </div>
      </div>

      {/* Charts and Recent Activities */}
             <div className="grid grid-cols-1 gap-6 lg:grid-cols-2">
            <FinancialPieChart stats={stats || undefined} />
               <ProjectCountChart stats={stats || undefined} />
             </div>

      {/* Additional Activities */}
      <div className="grid grid-cols-1 gap-6 lg:grid-cols-2">
        <UpcomingDeadlines tasks={stats?.upcomingDeadlines || []} />
        <RecentProjects projects={stats?.recentProjects || []} />
      </div>

    </div>
  );
};

export default Dashboard;
