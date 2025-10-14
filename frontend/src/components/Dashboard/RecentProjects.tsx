import React from 'react';
import { Project } from '../../types/Project';
import { Link } from 'react-router-dom';

interface RecentProjectsProps {
  projects: Project[];
}

const RecentProjects: React.FC<RecentProjectsProps> = ({ projects }) => {
  const getStatusColor = (status: string) => {
    switch (status) {
      case 'PLANNING':
        return 'bg-slate-700 text-slate-300';
      case 'IN_PROGRESS':
        return 'bg-blue-600/20 text-blue-300 border border-blue-500/30';
      case 'TESTING':
        return 'bg-yellow-600/20 text-yellow-300 border border-yellow-500/30';
      case 'COMPLETED':
        return 'bg-green-600/20 text-green-300 border border-green-500/30';
      case 'CANCELLED':
        return 'bg-red-600/20 text-red-300 border border-red-500/30';
      default:
        return 'bg-slate-700 text-slate-300';
    }
  };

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

  return (
    <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
      <div className="px-4 py-5 sm:p-6">
        <h3 className="text-lg leading-6 font-medium text-white mb-4">
          Recent Projects
        </h3>
        {projects.length === 0 ? (
          <p className="text-slate-400 text-sm">No projects yet</p>
        ) : (
          <div className="space-y-3">
            {projects.slice(0, 3).map((project) => (
              <div key={project.id} className="border-b border-slate-700/50 pb-3 last:border-b-0 last:pb-0">
                <div className="flex items-center justify-between">
                  <div className="flex-1 min-w-0">
                    <Link
                      to={`/projects/${project.id}`}
                      className="text-sm font-medium text-blue-400 hover:text-blue-300 truncate"
                    >
                      {project.name}
                    </Link>
                    <p className="text-xs text-slate-400 truncate">
                      {project.companyName}
                    </p>
                  </div>
                  <div className="flex items-center space-x-2">
                    <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getStatusColor(project.status)}`}>
                      {project.status.replace('_', ' ')}
                    </span>
                    <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getPriorityColor(project.priority)}`}>
                      {project.priority}
                    </span>
                  </div>
                </div>
                {project.progressPercentage !== undefined && (
                  <div className="mt-2">
                    <div className="flex items-center justify-between text-xs text-slate-400 mb-1">
                      <span>Progress</span>
                      <span>{project.progressPercentage}%</span>
                    </div>
                    <div className="w-full bg-slate-700 rounded-full h-1.5">
                      <div
                        className="bg-gradient-to-r from-blue-500 to-purple-500 h-1.5 rounded-full"
                        style={{ width: `${project.progressPercentage}%` }}
                      ></div>
                    </div>
                  </div>
                )}
              </div>
            ))}
          </div>
        )}
        {projects.length > 5 && (
          <div className="mt-4">
            <Link
              to="/projects"
              className="text-sm text-blue-400 hover:text-blue-300"
            >
              View all projects →
            </Link>
          </div>
        )}
      </div>
    </div>
  );
};

export default RecentProjects;
