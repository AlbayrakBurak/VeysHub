import React, { useState } from 'react';
import { Project } from '../../types/Project';
import { XMarkIcon } from '@heroicons/react/24/outline';
import dayjs from 'dayjs';

interface TaskFormProps {
  projects: Project[];
  onSubmit: (taskData: any) => void;
  onCancel: () => void;
}

const TaskForm: React.FC<TaskFormProps> = ({ projects, onSubmit, onCancel }) => {
  const [formData, setFormData] = useState({
    title: '',
    projectId: '',
    description: '',
    priority: 'MEDIUM' as 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT',
    assignee: '',
    startDate: '',
    dueDate: '',
  });

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    
    // Basic validation
    if (!formData.title.trim()) {
      alert('Task title is required');
      return;
    }

    if (!formData.projectId) {
      alert('Project is required');
      return;
    }

    const submitData = {
      ...formData,
      projectId: parseInt(formData.projectId),
      startDate: formData.startDate || undefined,
      dueDate: formData.dueDate || undefined,
      status: 'TODO' as const,
    };

    onSubmit(submitData);
  };

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value,
    }));
  };

  return (
    <div className="fixed inset-0 z-50 overflow-y-auto">
      <div className="flex min-h-screen items-center justify-center px-4 pt-4 pb-20 text-center sm:block sm:p-0">
        <div className="fixed inset-0 bg-black/50 backdrop-blur-sm transition-opacity" onClick={onCancel}></div>

        <div className="inline-block transform overflow-hidden rounded-xl bg-slate-800/95 backdrop-blur-sm px-8 pt-8 pb-8 text-left align-bottom shadow-2xl transition-all sm:my-8 sm:w-full sm:max-w-4xl sm:p-10 sm:align-middle border border-slate-700/50">
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-medium text-white">
              Add New Task
            </h3>
            <button
              onClick={onCancel}
              className="text-slate-400 hover:text-white transition-colors duration-200"
            >
              <XMarkIcon className="h-6 w-6" />
            </button>
          </div>

          <form onSubmit={handleSubmit} className="space-y-4">
            <div>
              <label htmlFor="title" className="block text-sm font-medium text-slate-300">
                Task Title *
              </label>
              <input
                type="text"
                name="title"
                id="title"
                required
                value={formData.title}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="projectId" className="block text-sm font-medium text-slate-300">
                Project *
              </label>
              <select
                name="projectId"
                id="projectId"
                required
                value={formData.projectId}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              >
                <option value="">Select a project</option>
                {projects.map((project) => (
                  <option key={project.id} value={project.id}>
                    {project.name} ({project.companyName})
                  </option>
                ))}
              </select>
            </div>

            <div>
              <label htmlFor="description" className="block text-sm font-medium text-slate-300">
                Description
              </label>
              <textarea
                name="description"
                id="description"
                rows={3}
                value={formData.description}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
              <div>
                <label htmlFor="priority" className="block text-sm font-medium text-slate-300">
                  Priority
                </label>
                <select
                  name="priority"
                  id="priority"
                  value={formData.priority}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                >
                  <option value="LOW">Low</option>
                  <option value="MEDIUM">Medium</option>
                  <option value="HIGH">High</option>
                  <option value="URGENT">Urgent</option>
                </select>
              </div>

              <div>
                <label htmlFor="assignee" className="block text-sm font-medium text-slate-300">
                  Assignee
                </label>
                <input
                  type="text"
                  name="assignee"
                  id="assignee"
                  value={formData.assignee}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>
            </div>

            <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
              <div>
                <label htmlFor="startDate" className="block text-sm font-medium text-slate-300">
                  Start Date
                </label>
                <input
                  type="date"
                  name="startDate"
                  id="startDate"
                  value={formData.startDate}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>

              <div>
                <label htmlFor="dueDate" className="block text-sm font-medium text-slate-300">
                  Due Date
                </label>
                <input
                  type="date"
                  name="dueDate"
                  id="dueDate"
                  value={formData.dueDate}
                  onChange={handleChange}
                  min={dayjs().format('YYYY-MM-DD')}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>
            </div>


            <div className="flex justify-end space-x-3 pt-4">
              <button
                type="button"
                onClick={onCancel}
                className="rounded-lg border border-slate-600 bg-slate-700 px-4 py-2 text-sm font-medium text-slate-300 shadow-sm hover:bg-slate-600 hover:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 transition-all duration-200"
              >
                Cancel
              </button>
              <button
                type="submit"
                className="rounded-lg border border-transparent bg-gradient-to-r from-blue-500 to-purple-500 px-4 py-2 text-sm font-medium text-white shadow-lg hover:from-blue-600 hover:to-purple-600 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 transition-all duration-200"
              >
                Create Task
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default TaskForm;
