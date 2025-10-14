import React from 'react';
import { Task } from '../../types/Task';
import TaskCard from './TaskCard';

interface KanbanColumnProps {
  tasks: Task[];
  status: string;
  onMoveTask: (taskId: number, newStatus: string) => void;
  onDeleteTask?: (taskId: number) => void;
}

const KanbanColumn: React.FC<KanbanColumnProps> = ({ tasks, status, onMoveTask, onDeleteTask }) => {
  const handleDragOver = (e: React.DragEvent) => {
    e.preventDefault();
  };

  const handleDrop = (e: React.DragEvent) => {
    e.preventDefault();
    const taskId = parseInt(e.dataTransfer.getData('taskId'));
    if (taskId && status !== e.dataTransfer.getData('currentStatus')) {
      onMoveTask(taskId, status);
    }
  };

  return (
    <div
      className="min-h-96 space-y-3"
      onDragOver={handleDragOver}
      onDrop={handleDrop}
    >
      {tasks.length === 0 ? (
        <div className="text-center py-8 text-slate-400">
          <p className="text-sm">No tasks</p>
        </div>
      ) : (
        tasks.map((task) => (
          <TaskCard key={task.id} task={task} onDelete={onDeleteTask} />
        ))
      )}
    </div>
  );
};

export default KanbanColumn;
