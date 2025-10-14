import React from 'react';
import { Task } from '../../types/Task';
import KanbanColumn from './KanbanColumn';

interface KanbanBoardProps {
  tasks: Task[];
  onMoveTask: (taskId: number, newStatus: string) => void;
  onDeleteTask?: (taskId: number) => void;
  selectedProject: string;
}

const KanbanBoard: React.FC<KanbanBoardProps> = ({ tasks, onMoveTask, onDeleteTask, selectedProject }) => {
  const columns = [
    { id: 'TODO', title: 'To Do', color: 'bg-slate-700' },
    { id: 'IN_PROGRESS', title: 'In Progress', color: 'bg-blue-600/20' },
    { id: 'TESTING', title: 'Testing', color: 'bg-yellow-600/20' },
    { id: 'DONE', title: 'Done', color: 'bg-green-600/20' },
  ];

  const getTasksForColumn = (status: string) => {
    let filteredTasks = tasks.filter(task => task.status === status);
    
    if (selectedProject !== 'ALL') {
      filteredTasks = filteredTasks.filter(task => task.projectId.toString() === selectedProject);
    }
    
    return filteredTasks.sort((a, b) => (a.position || 0) - (b.position || 0));
  };

  const getColumnColor = (status: string) => {
    switch (status) {
      case 'TODO':
        return 'border-slate-700';
      case 'IN_PROGRESS':
        return 'border-blue-500/30';
      case 'TESTING':
        return 'border-yellow-500/30';
      case 'DONE':
        return 'border-green-500/30';
      default:
        return 'border-slate-700';
    }
  };

  return (
    <div className="grid grid-cols-1 gap-6 lg:grid-cols-4">
      {columns.map((column) => (
        <div
          key={column.id}
          className={`bg-slate-800/50 backdrop-blur-sm rounded-xl border-2 ${getColumnColor(column.id)} p-4 shadow-xl`}
        >
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-medium text-white">{column.title}</h3>
            <span className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-slate-700 text-slate-300">
              {getTasksForColumn(column.id).length}
            </span>
          </div>
          <KanbanColumn
            tasks={getTasksForColumn(column.id)}
            status={column.id}
            onMoveTask={onMoveTask}
            onDeleteTask={onDeleteTask}
          />
        </div>
      ))}
    </div>
  );
};

export default KanbanBoard;
