import React from 'react';
import { Task } from '../../types/Task';
import dayjs from 'dayjs';
import relativeTime from 'dayjs/plugin/relativeTime';
import { TrashIcon } from '@heroicons/react/24/outline';

dayjs.extend(relativeTime);

interface TaskCardProps {
  task: Task;
  onDelete?: (taskId: number) => void;
}

const TaskCard: React.FC<TaskCardProps> = ({ task, onDelete }) => {
  const getPriorityColor = (priority: string) => {
    switch (priority) {
      case 'LOW':
        return 'bg-green-600/20 text-green-300 border-green-500/30';
      case 'MEDIUM':
        return 'bg-yellow-600/20 text-yellow-300 border-yellow-500/30';
      case 'HIGH':
        return 'bg-orange-600/20 text-orange-300 border-orange-500/30';
      case 'URGENT':
        return 'bg-red-600/20 text-red-300 border-red-500/30';
      default:
        return 'bg-slate-700 text-slate-300 border-slate-600';
    }
  };

  const getUrgencyColor = (dueDate?: string) => {
    if (!dueDate) return '';
    const daysUntilDue = dayjs(dueDate).diff(dayjs(), 'days');
    if (daysUntilDue < 0) return 'text-red-400'; // Overdue
    if (daysUntilDue === 0) return 'text-orange-400'; // Due today
    if (daysUntilDue <= 3) return 'text-yellow-400'; // Due soon
    return 'text-slate-400'; // Normal
  };

  const handleDragStart = (e: React.DragEvent) => {
    e.dataTransfer.setData('taskId', task.id.toString());
    e.dataTransfer.setData('currentStatus', task.status);
  };

  return (
    <div
      className="bg-slate-800/50 backdrop-blur-sm border border-slate-700/50 rounded-xl p-4 shadow-xl hover:shadow-2xl transition-all duration-300 cursor-move hover:border-slate-600/50"
      draggable
      onDragStart={handleDragStart}
    >
      <div className="flex items-start justify-between mb-2">
        <h4 className="text-sm font-medium text-white line-clamp-2 flex-1 mr-2">
          {task.title}
        </h4>
        <div className="flex items-center space-x-2">
          <span className={`inline-flex items-center px-2 py-1 rounded-full text-xs font-medium border ${getPriorityColor(task.priority)}`}>
            {task.priority}
          </span>
          {onDelete && (
            <button
              onClick={(e) => {
                e.stopPropagation();
                if (window.confirm('Are you sure you want to delete this task?')) {
                  onDelete(task.id);
                }
              }}
              className="text-red-400 hover:text-red-300 transition-colors p-1"
              title="Delete task"
            >
              <TrashIcon className="h-4 w-4" />
            </button>
          )}
        </div>
      </div>

      {task.description && (
        <p className="text-xs text-slate-400 mb-3 line-clamp-2">
          {task.description}
        </p>
      )}

      <div className="space-y-2 text-xs text-slate-400">
        <div className="flex items-center justify-between">
          <span className="font-medium text-slate-300">Project:</span>
          <span className="truncate ml-2">{task.projectName}</span>
        </div>

        {task.assignee && (
          <div className="flex items-center justify-between">
            <span className="font-medium text-slate-300">Assignee:</span>
            <span className="truncate ml-2">{task.assignee}</span>
          </div>
        )}

        {task.startDate && (
          <div className="flex items-center justify-between">
            <span className="font-medium text-slate-300">Start:</span>
            <span className="text-slate-400">
              {dayjs(task.startDate).format('MMM DD')}
            </span>
          </div>
        )}

        {task.dueDate && (
          <div className="flex items-center justify-between">
            <span className="font-medium text-slate-300">Due:</span>
            <span className={`${getUrgencyColor(task.dueDate)}`}>
              {dayjs(task.dueDate).fromNow()}
            </span>
          </div>
        )}

      </div>

    </div>
  );
};

export default TaskCard;
