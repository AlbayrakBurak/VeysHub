import React, { useState } from 'react';
import { Project } from '../../types/Project';
import { PencilIcon, TrashIcon, ChevronDownIcon, ChevronRightIcon } from '@heroicons/react/24/outline';
import dayjs from 'dayjs';
import { formatTurkishCurrency } from '../../utils/formatters';

interface ProjectListProps {
  projects: Project[];
  onEdit: (project: Project) => void;
  onDelete: (id: number) => void;
}

const ProjectList: React.FC<ProjectListProps> = ({ projects, onEdit, onDelete }) => {
  const [searchTerm, setSearchTerm] = useState('');
  const [statusFilter, setStatusFilter] = useState<string>('ALL');
  const [priorityFilter, setPriorityFilter] = useState<string>('ALL');
  const [expandedCards, setExpandedCards] = useState<Set<number>>(new Set());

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

  const toggleCardExpansion = (projectId: number) => {
    setExpandedCards(prev => {
      const newSet = new Set(prev);
      if (newSet.has(projectId)) {
        newSet.delete(projectId);
      } else {
        newSet.add(projectId);
      }
      return newSet;
    });
  };

  const filteredProjects = projects
    .filter((project) => {
      const matchesSearch = project.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
                           project.companyName?.toLowerCase().includes(searchTerm.toLowerCase()) ||
                           project.description?.toLowerCase().includes(searchTerm.toLowerCase());
      const matchesStatus = statusFilter === 'ALL' || project.status === statusFilter;
      const matchesPriority = priorityFilter === 'ALL' || project.priority === priorityFilter;
      return matchesSearch && matchesStatus && matchesPriority;
    })
    .sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime()); // En yeni üstte

  if (projects.length === 0) {
    return (
      <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
        <div className="px-4 py-5 sm:p-6">
          <div className="text-center">
            <h3 className="text-lg font-medium text-white mb-2">No projects yet</h3>
            <p className="text-slate-400">Get started by adding your first project.</p>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="space-y-4">
      {/* Filters */}
      <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl p-4 border border-slate-700/50">
        <div className="flex flex-col sm:flex-row gap-4">
          <div className="flex-1">
            <input
              type="text"
              placeholder="Search projects..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              className="block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white placeholder-slate-400 shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
            />
          </div>
          <div className="sm:w-48">
            <select
              value={statusFilter}
              onChange={(e) => setStatusFilter(e.target.value)}
              className="block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
            >
              <option value="ALL">All Statuses</option>
              <option value="PLANNING">Planning</option>
              <option value="IN_PROGRESS">In Progress</option>
              <option value="TESTING">Testing</option>
              <option value="COMPLETED">Completed</option>
              <option value="CANCELLED">Cancelled</option>
            </select>
          </div>
          <div className="sm:w-48">
            <select
              value={priorityFilter}
              onChange={(e) => setPriorityFilter(e.target.value)}
              className="block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
            >
              <option value="ALL">All Priorities</option>
              <option value="LOW">Low</option>
              <option value="MEDIUM">Medium</option>
              <option value="HIGH">High</option>
              <option value="URGENT">Urgent</option>
            </select>
          </div>
        </div>
      </div>

      {/* Project List */}
      <div className="space-y-3">
        {filteredProjects.map((project) => {
          const isExpanded = expandedCards.has(project.id);
          
          return (
            <div key={project.id} className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50 hover:border-slate-600/50 transition-all duration-300">
              {/* Card Header - Always Visible */}
              <div 
                className="px-4 py-4 sm:px-6 sm:py-5 cursor-pointer"
                onClick={() => toggleCardExpansion(project.id)}
              >
                <div className="flex items-center justify-between">
                  <div className="flex items-center space-x-3">
                    {isExpanded ? (
                      <ChevronDownIcon className="h-5 w-5 text-slate-400" />
                    ) : (
                      <ChevronRightIcon className="h-5 w-5 text-slate-400" />
                    )}
                    <div>
                      <h3 className="text-lg font-medium text-white">
                        {project.name}
                      </h3>
                      <p className="text-sm text-slate-400">{project.companyName}</p>
                    </div>
                  </div>
                  <div className="flex items-center space-x-3">
                    <div className="flex space-x-2">
                      <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getStatusColor(project.status)}`}>
                        {project.status.replace('_', ' ')}
                      </span>
                      <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getPriorityColor(project.priority)}`}>
                        {project.priority}
                      </span>
                    </div>
                    <div className="flex space-x-2">
                      <button
                        onClick={(e) => {
                          e.stopPropagation();
                          onEdit(project);
                        }}
                        className="inline-flex items-center px-2 py-1 border border-slate-600 bg-slate-700 shadow-sm text-xs font-medium rounded text-slate-300 hover:bg-slate-600 hover:text-white focus:outline-none focus:ring-1 focus:ring-blue-500 transition-all duration-200"
                      >
                        <PencilIcon className="h-3 w-3 mr-1" />
                        Edit
                      </button>
                      <button
                        onClick={(e) => {
                          e.stopPropagation();
                          onDelete(project.id);
                        }}
                        className="inline-flex items-center px-2 py-1 border border-transparent text-xs font-medium rounded text-white bg-red-600 hover:bg-red-700 focus:outline-none focus:ring-1 focus:ring-red-500 transition-all duration-200"
                      >
                        <TrashIcon className="h-3 w-3 mr-1" />
                        Delete
                      </button>
                    </div>
                  </div>
                </div>
              </div>

              {/* Expandable Content */}
              <div className={`overflow-hidden transition-all duration-300 ease-in-out ${
                isExpanded ? 'max-h-96 opacity-100' : 'max-h-0 opacity-0'
              }`}>
                <div className="px-4 pb-4 sm:px-6 sm:pb-6 border-t border-slate-700/50">
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mt-4">
                    {/* Left Column */}
                    <div className="space-y-3">
                      {project.description && (
                        <div>
                          <span className="text-sm font-medium text-slate-300">Description:</span>
                          <p className="text-sm text-slate-400 mt-1">{project.description}</p>
                        </div>
                      )}
                      
                      <div className="grid grid-cols-2 gap-4">
                        {project.startDate && (
                          <div>
                            <span className="text-sm font-medium text-slate-300">Start Date:</span>
                            <p className="text-sm text-slate-400">{dayjs(project.startDate).format('MMM DD, YYYY')}</p>
                          </div>
                        )}
                        {project.endDate && (
                          <div>
                            <span className="text-sm font-medium text-slate-300">End Date:</span>
                            <p className="text-sm text-slate-400">{dayjs(project.endDate).format('MMM DD, YYYY')}</p>
                          </div>
                        )}
                      </div>

                      {project.proposalDocument && (
                        <div>
                          <span className="text-sm font-medium text-slate-300">Proposal Document:</span>
                          <div className="mt-1">
                            <a
                              href={`http://localhost:8080/api/files/download/${project.proposalDocument.split('/').pop()}`}
                              target="_blank"
                              rel="noopener noreferrer"
                              className="text-sm text-blue-400 hover:text-blue-300 underline"
                            >
                              View PDF
                            </a>
                          </div>
                        </div>
                      )}
                    </div>

                    {/* Right Column - Financial Info */}
                    <div className="space-y-3">
                      <h4 className="text-sm font-medium text-slate-300">Financial Information</h4>
                      <div className="grid grid-cols-1 gap-2">
                        {project.totalCost && (
                          <div className="flex justify-between">
                            <span className="text-sm text-slate-400">Total Cost:</span>
                            <span className="text-sm font-medium text-slate-300">{formatTurkishCurrency(project.totalCost)}</span>
                          </div>
                        )}
                        {project.quotedPrice && (
                          <div className="flex justify-between">
                            <span className="text-sm text-slate-400">Quoted Price:</span>
                            <span className="text-sm font-medium text-slate-300">{formatTurkishCurrency(project.quotedPrice)}</span>
                          </div>
                        )}
                        {project.agreedPrice && (
                          <div className="flex justify-between">
                            <span className="text-sm text-slate-400">Agreed Price:</span>
                            <span className="text-sm font-medium text-slate-300">{formatTurkishCurrency(project.agreedPrice)}</span>
                          </div>
                        )}
                        {project.paymentMade !== undefined && project.paymentMade !== null && (
                          <div className="flex justify-between">
                            <span className="text-sm text-slate-400">Payment Made:</span>
                            <span className="text-sm font-medium text-slate-300">{formatTurkishCurrency(project.paymentMade)}</span>
                          </div>
                        )}
                      </div>
                    </div>
                  </div>

                  {/* Progress Bar */}
                  {project.progressPercentage !== undefined && (
                    <div className="mt-4">
                      <div className="flex items-center justify-between text-xs text-slate-400 mb-2">
                        <span>Progress</span>
                        <span>{project.progressPercentage}%</span>
                      </div>
                      <div className="w-full bg-slate-700 rounded-full h-2">
                        <div
                          className="bg-gradient-to-r from-blue-500 to-purple-500 h-2 rounded-full transition-all duration-300"
                          style={{ width: `${project.progressPercentage}%` }}
                        ></div>
                      </div>
                    </div>
                  )}
                </div>
              </div>
            </div>
          );
        })}
      </div>

      {filteredProjects.length === 0 && projects.length > 0 && (
        <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
          <div className="px-4 py-5 sm:p-6">
            <div className="text-center">
              <h3 className="text-lg font-medium text-white mb-2">No projects found</h3>
              <p className="text-slate-400">Try adjusting your search or filter criteria.</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default ProjectList;
