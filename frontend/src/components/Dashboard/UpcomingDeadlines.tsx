import React from 'react';
import { Task } from '../../types/Task';
import { Link } from 'react-router-dom';
import dayjs from 'dayjs';
import relativeTime from 'dayjs/plugin/relativeTime';

dayjs.extend(relativeTime);

interface UpcomingDeadlinesProps {
  tasks: Task[];
}

const UpcomingDeadlines: React.FC<UpcomingDeadlinesProps> = ({ tasks }) => {
  const getPriorityColor = (priority: string) => {
    switch (priority) {
      case 'LOW':
        return 'bg-green-600/20 text-green-300 border border-green-500/30';
      case 'MEDIUM':
        return 'bg-yellow-600/20 text-yellow-300 border border-yellow-500/30';
      case 'HIGH':
        return 'bg-orange-600/20 text-orange-300 border border-orange-500/30';
      case 'URGENT':
        return 'bg-red-600/20 text-red-300 border border-red-500/30';
      default:
        return 'bg-slate-700 text-slate-300';
    }
  };

  const getUrgencyColor = (dueDate: string) => {
    const daysUntilDue = dayjs(dueDate).diff(dayjs(), 'days');
    if (daysUntilDue < 0) return 'text-red-400'; // Overdue
    if (daysUntilDue === 0) return 'text-orange-400'; // Due today
    if (daysUntilDue <= 3) return 'text-yellow-400'; // Due soon
    return 'text-slate-400'; // Normal
  };

  return (
    <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
      <div className="px-4 py-5 sm:p-6">
        <h3 className="text-lg leading-6 font-medium text-white mb-4">
          Upcoming Deadlines
        </h3>
        {tasks.length === 0 ? (
          <p className="text-slate-400 text-sm">No upcoming deadlines</p>
        ) : (
          <div className="space-y-3">
            {tasks.slice(0, 3).map((task) => (
              <div key={task.id} className="border-b border-slate-700/50 pb-3 last:border-b-0 last:pb-0">
                <div className="flex items-center justify-between">
                  <div className="flex-1 min-w-0">
                    <Link
                      to={task.companyId ? `/kanban/${task.companyId}` : "/kanban"}
                      className="text-sm font-medium text-blue-400 hover:text-blue-300 truncate"
                    >
                      {task.title}
                    </Link>
                    <p className="text-xs text-slate-400 truncate">
                      {task.projectName}
                    </p>
                    {task.assignee && (
                      <p className="text-xs text-slate-500">
                        Assigned to: {task.assignee}
                      </p>
                    )}
                  </div>
                  <div className="flex flex-col items-end space-y-1">
                    <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getPriorityColor(task.priority)}`}>
                      {task.priority}
                    </span>
                    {task.dueDate && (
                      <span className={`text-xs ${getUrgencyColor(task.dueDate)}`}>
                        {dayjs(task.dueDate).fromNow()}
                      </span>
                    )}
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
        {tasks.length > 5 && (
          <div className="mt-4">
            <Link
              to="/kanban"
              className="text-sm text-blue-400 hover:text-blue-300"
            >
              View all tasks →
            </Link>
          </div>
        )}
      </div>
    </div>
  );
};

export default UpcomingDeadlines;
