import React from 'react';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Tooltip,
  Legend,
} from 'chart.js';
import { Line } from 'react-chartjs-2';
import { DashboardStats, MonthlyProjectCountData } from '../../types/DashboardStats';

ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Tooltip,
  Legend
);

interface ProjectCountChartProps {
  stats?: DashboardStats;
}

const ProjectCountChart: React.FC<ProjectCountChartProps> = ({ stats }) => {
  // Use real data from backend or fallback to default
  const monthlyData = stats?.monthlyProjectCountData || [];
  
  const months = [
    'Ocak', 'Şubat', 'Mart', 'Nisan', 'Mayıs', 'Haziran',
    'Temmuz', 'Ağustos', 'Eylül', 'Ekim', 'Kasım', 'Aralık'
  ];

  // If we have real data, use it; otherwise show current month only
  const labels = monthlyData.length > 0 ? monthlyData.map(item => item.month) : months;
  const data = monthlyData.length > 0 ? monthlyData.map(item => item.count) : [0];

  const chartData = {
    labels,
    datasets: [
      {
         label: 'Project Count',
        data,
        borderColor: 'rgb(59, 130, 246)',
        backgroundColor: 'rgba(59, 130, 246, 0.1)',
        tension: 0.4,
        fill: true,
        pointBackgroundColor: 'rgb(59, 130, 246)',
        pointBorderColor: 'rgb(59, 130, 246)',
        pointHoverBackgroundColor: 'rgb(59, 130, 246)',
        pointHoverBorderColor: 'rgb(59, 130, 246)',
      },
    ],
  };

  const options = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      title: {
        display: true,
        text: 'Monthly Project Distribution',
        color: '#f8fafc', // white
        font: {
          size: 16,
          weight: 'bold' as const,
        },
      },
      legend: {
        labels: {
          color: '#e2e8f0', // slate-200
          font: {
            size: 12,
          },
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
            const value = context.parsed.y || 0;
            return `Project Count: ${value}`;
          },
        },
      },
    },
    scales: {
      x: {
        grid: {
          color: 'rgba(71, 85, 105, 0.3)', // slate-600 with opacity
        },
        ticks: {
          color: '#94a3b8', // slate-400
        },
      },
      y: {
        grid: {
          color: 'rgba(71, 85, 105, 0.3)', // slate-600 with opacity
        },
        ticks: {
          color: '#94a3b8', // slate-400
          stepSize: 1,
          callback: function(value: any) {
            return Math.floor(value);
          },
        },
        beginAtZero: true,
      },
    },
  };

  return (
    <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50 p-6">
      <div className="flex items-center justify-between mb-4">
        <h3 className="text-lg font-medium text-white">Project Intensity</h3>
        <div className="flex items-center space-x-2">
          <div className="w-3 h-3 rounded-full bg-blue-500"></div>
          <span className="text-sm text-slate-400">Monthly Project Count</span>
        </div>
      </div>
      <div className="h-64">
        <Line data={chartData} options={options} />
      </div>
    </div>
  );
};

export default ProjectCountChart;
