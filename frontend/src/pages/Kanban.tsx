import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { useParams } from 'react-router-dom';
import { AppDispatch, RootState } from '../store/store';
import { fetchTasksByStatus, moveTask, createTask, deleteTask } from '../store/slices/taskSlice';
import { fetchProjects } from '../store/slices/projectSlice';
import { fetchCompanies } from '../store/slices/companySlice';
import KanbanBoard from '../components/Kanban/KanbanBoard';
import TaskForm from '../components/Kanban/TaskForm';
import { PlusIcon, BuildingOfficeIcon } from '@heroicons/react/24/outline';

const Kanban: React.FC = () => {
  const dispatch = useDispatch<AppDispatch>();
  const { companyId } = useParams<{ companyId?: string }>();
  const { tasks, loading, error } = useSelector((state: RootState) => state.tasks);
  const { projects } = useSelector((state: RootState) => state.projects);
  const { companies } = useSelector((state: RootState) => state.companies);
  const [showForm, setShowForm] = useState(false);
  const [selectedProject, setSelectedProject] = useState<string>('ALL');

  // Get current company info
  const currentCompany = companies.find(c => c.id.toString() === companyId);

  useEffect(() => {
    dispatch(fetchCompanies());
    dispatch(fetchProjects());
    
    if (companyId) {
      // Fetch tasks for specific company's projects
      ['TODO', 'IN_PROGRESS', 'TESTING', 'DONE'].forEach(status => {
        dispatch(fetchTasksByStatus(status));
      });
    } else {
      // Fetch all tasks if no company selected
      ['TODO', 'IN_PROGRESS', 'TESTING', 'DONE'].forEach(status => {
        dispatch(fetchTasksByStatus(status));
      });
    }
  }, [dispatch, companyId]);

  const handleCreateTask = async (taskData: any) => {
    const result = await dispatch(createTask(taskData));
    setShowForm(false);
    
    // Only refresh if createTask failed or we need to ensure data consistency
    if (createTask.rejected.match(result)) {
      ['TODO', 'IN_PROGRESS', 'TESTING', 'DONE'].forEach(status => {
        dispatch(fetchTasksByStatus(status));
      });
    }
  };

  const handleMoveTask = async (taskId: number, newStatus: string) => {
    const result = await dispatch(moveTask({ id: taskId, status: newStatus }));
    
    // Only refresh if moveTask failed
    if (moveTask.rejected.match(result)) {
      ['TODO', 'IN_PROGRESS', 'TESTING', 'DONE'].forEach(status => {
        dispatch(fetchTasksByStatus(status));
      });
    }
  };

  const handleDeleteTask = async (taskId: number) => {
    await dispatch(deleteTask(taskId));
  };

  // Filter projects by company
  const companyProjects = companyId 
    ? projects.filter(project => project.companyId.toString() === companyId)
    : projects;

  // Filter tasks by company projects
  const filteredTasks = companyId 
    ? tasks.filter(task => {
        const project = projects.find(p => p.id === task.projectId);
        return project && project.companyId.toString() === companyId;
      })
    : tasks;


  if (loading) {
    return (
      <div className="flex items-center justify-center h-64">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-500"></div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <div className="sm:flex sm:items-center">
        <div className="sm:flex-auto">
          {companyId && currentCompany ? (
            <div className="flex items-center space-x-3">
              <BuildingOfficeIcon className="h-8 w-8 text-blue-400" />
              <div>
                <h1 className="text-2xl font-bold text-white">{currentCompany.name} - Kanban Board</h1>
                <p className="mt-1 text-sm text-slate-400">
                  Manage tasks for {currentCompany.name} projects
                </p>
              </div>
            </div>
          ) : (
            <div>
              <h1 className="text-2xl font-bold text-white">Kanban Board</h1>
              <p className="mt-1 text-sm text-slate-400">
                Select a company from the sidebar to view their tasks
              </p>
            </div>
          )}
        </div>
        <div className="mt-4 sm:mt-0 sm:ml-16 sm:flex-none flex space-x-3">
          {companyId && (
            <select
              value={selectedProject}
              onChange={(e) => setSelectedProject(e.target.value)}
              className="rounded-lg border border-slate-600 bg-slate-700 px-4 py-3 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-900 sm:text-sm"
            >
              <option value="ALL">All Projects</option>
              {companyProjects.map((project) => (
                <option key={project.id} value={project.id}>
                  {project.name}
                </option>
              ))}
            </select>
          )}
          <button
            type="button"
            onClick={() => setShowForm(true)}
            className="inline-flex items-center justify-center rounded-lg border border-transparent bg-gradient-to-r from-blue-500 to-purple-500 px-4 py-2 text-sm font-medium text-white shadow-lg hover:from-blue-600 hover:to-purple-600 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-900 sm:w-auto transition-all duration-200"
          >
            <PlusIcon className="-ml-1 mr-2 h-5 w-5" aria-hidden="true" />
            Add Task
          </button>
        </div>
      </div>

      {error && (
        <div className="bg-red-900/20 border border-red-500/30 rounded-lg p-4 backdrop-blur-sm">
          <div className="flex">
            <div className="ml-3">
              <h3 className="text-sm font-medium text-red-300">Error</h3>
              <div className="mt-2 text-sm text-red-400">{error}</div>
            </div>
          </div>
        </div>
      )}

      {showForm && (
        <TaskForm
          projects={companyProjects}
          onSubmit={handleCreateTask}
          onCancel={() => setShowForm(false)}
        />
      )}

      {companyId ? (
        <KanbanBoard
          tasks={filteredTasks}
          onMoveTask={handleMoveTask}
          onDeleteTask={handleDeleteTask}
          selectedProject={selectedProject}
        />
      ) : (
        <div className="text-center py-12">
          <BuildingOfficeIcon className="mx-auto h-12 w-12 text-slate-400" />
          <h3 className="mt-2 text-sm font-medium text-white">No Company Selected</h3>
          <p className="mt-1 text-sm text-slate-400">
            Please select a company from the sidebar to view their Kanban board.
          </p>
        </div>
      )}
    </div>
  );
};

export default Kanban;
