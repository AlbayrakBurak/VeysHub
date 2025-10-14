import React from 'react';

interface StatsCardProps {
  name: string;
  value: string | number;
  icon: React.ComponentType<React.SVGProps<SVGSVGElement>>;
  color: string;
}

const StatsCard: React.FC<StatsCardProps> = ({ name, value, icon: Icon, color }) => {
  return (
    <div className="bg-slate-800/50 backdrop-blur-sm overflow-hidden shadow-xl rounded-xl border border-slate-700/50 hover:border-slate-600/50 transition-all duration-300 hover:shadow-2xl">
      <div className="p-5">
        <div className="flex items-center">
          <div className="flex-shrink-0">
            <div className={`p-3 rounded-lg ${color} shadow-lg`}>
              <Icon className="h-6 w-6 text-white" aria-hidden="true" />
            </div>
          </div>
          <div className="ml-5 w-0 flex-1">
            <dl>
              <dt className="text-sm font-medium text-slate-400 truncate">
                {name}
              </dt>
              <dd className="text-lg font-semibold text-white">
                {value}
              </dd>
            </dl>
          </div>
        </div>
      </div>
    </div>
  );
};

export default StatsCard;
