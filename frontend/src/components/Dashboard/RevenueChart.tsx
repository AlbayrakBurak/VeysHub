import React from 'react';
import {
  Chart as ChartJS,
  ArcElement,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Tooltip,
  Legend,
} from 'chart.js';
import { Pie, Line } from 'react-chartjs-2';
import { DashboardStats } from '../../types/DashboardStats';

ChartJS.register(
  ArcElement,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Tooltip,
  Legend
);

interface FinancialPieChartProps {
  stats?: DashboardStats;
}

const FinancialPieChart: React.FC<FinancialPieChartProps> = ({ stats }) => {
  // Financial data for pie chart (Net Profit = Payment Made - Total Cost, no pending payment)
  const totalCost = Math.abs(stats?.totalCost || 0);
  const netProfit = Math.abs(stats?.netProfit || 0);
  const expectedPayment = Math.abs(stats?.pendingPayment || 0);

  const chartData = {
    labels: ['Total Cost', 'Net Profit', 'Expected Payment'],
    datasets: [
      {
        data: [totalCost, netProfit, expectedPayment],
        backgroundColor: [
          'rgba(239, 68, 68, 0.8)',   // Red for Total Cost
          'rgba(34, 197, 94, 0.8)',   // Green for Net Profit
          'rgba(59, 130, 246, 0.8)',  // Blue for Expected Payment
        ],
        borderColor: [
          'rgb(239, 68, 68)',   // Red border
          'rgb(34, 197, 94)',   // Green border
          'rgb(59, 130, 246)',  // Blue border
        ],
        borderWidth: 2,
      },
    ],
  };

  const options = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      title: {
        display: true,
        text: 'Financial Distribution',
        color: '#f8fafc', // white
        font: {
          size: 16,
          weight: 'bold' as const,
        },
      },
      legend: {
        position: 'bottom' as const,
        labels: {
          color: '#e2e8f0', // slate-200
          font: {
            size: 12,
          },
          padding: 20,
        },
      },
      tooltip: {
        backgroundColor: 'rgba(15, 23, 42, 0.95)', // slate-900
        titleColor: '#f1f5f9', // slate-100
        bodyColor: '#cbd5e1', // slate-300
        borderColor: '#475569', // slate-600
        borderWidth: 1,
        callbacks: {
          label: function(context: any) {
            const label = context.label || '';
            const value = context.parsed || 0;
            return `${label}: ${value.toLocaleString('tr-TR')} ₺`;
          },
        },
      },
    },
  };

  return (
    <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50 p-6">
      <div className="flex items-center justify-between mb-4">
        <h3 className="text-lg font-medium text-white">Financial Distribution</h3>
      </div>
      <div className="h-64">
        <Pie data={chartData} options={options} />
      </div>
    </div>
  );
};

export default FinancialPieChart;
