import React, { useState } from 'react';
import { Company } from '../../types/Company';
import { PencilIcon, TrashIcon } from '@heroicons/react/24/outline';

interface CompanyListProps {
  companies: Company[];
  onEdit: (company: Company) => void;
  onDelete: (id: number) => void;
}

const CompanyList: React.FC<CompanyListProps> = ({ companies, onEdit, onDelete }) => {
  const [searchTerm, setSearchTerm] = useState('');
  const [statusFilter, setStatusFilter] = useState<string>('ALL');

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'ACTIVE':
        return 'bg-green-600/20 text-green-300 border border-green-500/30';
      case 'INACTIVE':
        return 'bg-red-600/20 text-red-300 border border-red-500/30';
      case 'POTENTIAL':
        return 'bg-yellow-600/20 text-yellow-300 border border-yellow-500/30';
      default:
        return 'bg-slate-700 text-slate-300';
    }
  };

  const filteredCompanies = companies.filter((company) => {
    const matchesSearch = company.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         company.contactPerson?.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         company.email?.toLowerCase().includes(searchTerm.toLowerCase());
    const matchesStatus = statusFilter === 'ALL' || company.status === statusFilter;
    return matchesSearch && matchesStatus;
  });

  if (companies.length === 0) {
    return (
      <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
        <div className="px-4 py-5 sm:p-6">
          <div className="text-center">
            <h3 className="text-lg font-medium text-white mb-2">No companies yet</h3>
            <p className="text-slate-400">Get started by adding your first company.</p>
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
              placeholder="Search companies..."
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
              <option value="ACTIVE">Active</option>
              <option value="INACTIVE">Inactive</option>
              <option value="POTENTIAL">Potential</option>
            </select>
          </div>
        </div>
      </div>

      {/* Company Grid */}
      <div className="grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-3">
        {filteredCompanies.map((company) => (
          <div key={company.id} className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50 hover:border-slate-600/50 transition-all duration-300">
            <div className="px-4 py-5 sm:p-6">
              <div className="flex items-center justify-between mb-3">
                <h3 className="text-lg font-medium text-white truncate">
                  {company.name}
                </h3>
                <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getStatusColor(company.status)}`}>
                  {company.status}
                </span>
              </div>

              <div className="space-y-2 text-sm text-slate-400">
                {company.contactPerson && (
                  <p><span className="font-medium text-slate-300">Contact:</span> {company.contactPerson}</p>
                )}
                {company.email && (
                  <p><span className="font-medium text-slate-300">Email:</span> {company.email}</p>
                )}
                {company.phone && (
                  <p><span className="font-medium text-slate-300">Phone:</span> {company.phone}</p>
                )}
                {company.website && (
                  <p><span className="font-medium text-slate-300">Website:</span> 
                    <a href={company.website} target="_blank" rel="noopener noreferrer" className="text-blue-400 hover:text-blue-300 ml-1">
                      {company.website}
                    </a>
                  </p>
                )}
              </div>

              {company.notes && (
                <div className="mt-3">
                  <p className="text-sm text-slate-400">
                    <span className="font-medium text-slate-300">Notes:</span> {company.notes}
                  </p>
                </div>
              )}

              <div className="mt-4 flex justify-end space-x-2">
                <button
                  onClick={() => onEdit(company)}
                  className="inline-flex items-center px-3 py-2 border border-slate-600 bg-slate-700 shadow-sm text-sm leading-4 font-medium rounded-lg text-slate-300 hover:bg-slate-600 hover:text-white focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-slate-800 focus:ring-blue-500 transition-all duration-200"
                >
                  <PencilIcon className="h-4 w-4 mr-1" />
                  Edit
                </button>
                <button
                  onClick={() => onDelete(company.id)}
                  className="inline-flex items-center px-3 py-2 border border-transparent text-sm leading-4 font-medium rounded-lg text-white bg-red-600 hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-slate-800 focus:ring-red-500 transition-all duration-200"
                >
                  <TrashIcon className="h-4 w-4 mr-1" />
                  Delete
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>

      {filteredCompanies.length === 0 && companies.length > 0 && (
        <div className="bg-slate-800/50 backdrop-blur-sm shadow-xl rounded-xl border border-slate-700/50">
          <div className="px-4 py-5 sm:p-6">
            <div className="text-center">
              <h3 className="text-lg font-medium text-white mb-2">No companies found</h3>
              <p className="text-slate-400">Try adjusting your search or filter criteria.</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default CompanyList;
