import React, { useState, useEffect } from 'react';
import { Project } from '../../types/Project';
import { Company } from '../../types/Company';
import { XMarkIcon } from '@heroicons/react/24/outline';

interface ProjectFormProps {
  project?: Project | null;
  companies: Company[];
  onSubmit: (id: number | null, projectData: any) => void;
  onCancel: () => void;
}

const ProjectForm: React.FC<ProjectFormProps> = ({ project, companies, onSubmit, onCancel }) => {
  const [formData, setFormData] = useState({
    name: '',
    companyId: '',
    description: '',
    startDate: '',
    endDate: '',
    totalCost: '',
    quotedPrice: '',
    paymentMade: '',
    agreedPrice: '',
    proposalDocument: '',
    status: 'PLANNING' as 'PLANNING' | 'IN_PROGRESS' | 'TESTING' | 'COMPLETED' | 'CANCELLED',
    priority: 'MEDIUM' as 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT',
    progressPercentage: 0,
  });

  const [uploadedFile, setUploadedFile] = useState<File | null>(null);
  const [uploading, setUploading] = useState(false);

  useEffect(() => {
    if (project) {
      setFormData({
        name: project.name,
        companyId: project.companyId.toString(),
        description: project.description || '',
        startDate: project.startDate ? project.startDate.split('T')[0] : '',
        endDate: project.endDate ? project.endDate.split('T')[0] : '',
        totalCost: project.totalCost?.toString() || '',
        quotedPrice: project.quotedPrice?.toString() || '',
        paymentMade: project.paymentMade?.toString() || '',
        agreedPrice: project.agreedPrice?.toString() || '',
        proposalDocument: project.proposalDocument || '',
        status: project.status,
        priority: project.priority,
        progressPercentage: project.progressPercentage || 0,
      });
    }
  }, [project]);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    
    // Basic validation
    if (!formData.name.trim()) {
      alert('Project name is required');
      return;
    }

    if (!formData.companyId) {
      alert('Company is required');
      return;
    }

    const submitData = {
      ...formData,
      companyId: parseInt(formData.companyId),
      totalCost: formData.totalCost ? parseFloat(formData.totalCost) : undefined,
      quotedPrice: formData.quotedPrice ? parseFloat(formData.quotedPrice) : undefined,
      paymentMade: formData.paymentMade ? parseFloat(formData.paymentMade) : undefined,
      agreedPrice: formData.agreedPrice ? parseFloat(formData.agreedPrice) : undefined,
      progressPercentage: formData.progressPercentage,
    };

    if (project) {
      onSubmit(project.id, submitData);
    } else {
      onSubmit(null, submitData);
    }
  };

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleFileUpload = async (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;

    // Check if it's a PDF
    if (file.type !== 'application/pdf') {
      alert('Please select a PDF file');
      return;
    }

    // Check if company and project name are filled
    if (!formData.companyId || !formData.name.trim()) {
      alert('Please fill in Company and Project Name before uploading the proposal document');
      return;
    }

    setUploading(true);
    setUploadedFile(file);

    try {
      const formDataToSend = new FormData();
      formDataToSend.append('file', file);
      
      // Get company name
      const selectedCompany = companies.find(c => c.id.toString() === formData.companyId);
      const companyName = selectedCompany?.name || 'Unknown Company';
      
      formDataToSend.append('companyName', companyName);
      formDataToSend.append('projectName', formData.name);

      const response = await fetch('http://localhost:8080/api/files/upload/proposal', {
        method: 'POST',
        body: formDataToSend,
      });

      if (response.ok) {
        const filePath = await response.text();
        setFormData(prev => ({
          ...prev,
          proposalDocument: filePath,
        }));
      } else {
        alert('Failed to upload file');
        setUploadedFile(null);
      }
    } catch (error) {
      console.error('Upload error:', error);
      alert('Failed to upload file');
      setUploadedFile(null);
    } finally {
      setUploading(false);
    }
  };

  return (
    <div className="fixed inset-0 z-50 overflow-y-auto">
      <div className="flex min-h-screen items-center justify-center px-4 pt-4 pb-20 text-center sm:block sm:p-0">
        <div className="fixed inset-0 bg-black/50 backdrop-blur-sm transition-opacity" onClick={onCancel}></div>

        <div className="inline-block transform overflow-hidden rounded-xl bg-slate-800/95 backdrop-blur-sm px-8 pt-8 pb-8 text-left align-bottom shadow-2xl transition-all sm:my-8 sm:w-full sm:max-w-5xl sm:p-10 sm:align-middle border border-slate-700/50">
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-medium text-white">
              {project ? 'Edit Project' : 'Add New Project'}
            </h3>
            <button
              onClick={onCancel}
              className="text-slate-400 hover:text-white transition-colors duration-200"
            >
              <XMarkIcon className="h-6 w-6" />
            </button>
          </div>

          <form onSubmit={handleSubmit} className="space-y-4">
            <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
              <div>
                <label htmlFor="name" className="block text-sm font-medium text-slate-300">
                  Project Name *
                </label>
                <input
                  type="text"
                  name="name"
                  id="name"
                  required
                  value={formData.name}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>

              <div>
                <label htmlFor="companyId" className="block text-sm font-medium text-slate-300">
                  Company *
                </label>
                <select
                  name="companyId"
                  id="companyId"
                  required
                  value={formData.companyId}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                >
                  <option value="">Select a company</option>
                  {companies.map((company) => (
                    <option key={company.id} value={company.id}>
                      {company.name}
                    </option>
                  ))}
                </select>
              </div>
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

            <div>
              <label htmlFor="proposalDocument" className="block text-sm font-medium text-slate-300">
                Proposal Document (PDF) - Fill Company & Project Name First
              </label>
              <div className="mt-1">
                <input
                  type="file"
                  accept=".pdf"
                  onChange={handleFileUpload}
                  disabled={uploading}
                  className="block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm file:mr-4 file:py-2 file:px-4 file:rounded-md file:border-0 file:text-sm file:font-medium file:bg-blue-500 file:text-white hover:file:bg-blue-600"
                />
                {uploading && (
                  <p className="mt-2 text-sm text-blue-400">Uploading...</p>
                )}
                {formData.proposalDocument && !uploading && (
                  <div className="mt-2 flex items-center space-x-2">
                    <span className="text-sm text-green-400">✓ Document uploaded</span>
                    <a
                      href={`http://localhost:8080/api/files/download/${formData.proposalDocument.split('/').pop()}`}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="text-sm text-blue-400 hover:text-blue-300 underline"
                    >
                      View PDF
                    </a>
                  </div>
                )}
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
                <label htmlFor="endDate" className="block text-sm font-medium text-slate-300">
                  End Date
                </label>
                <input
                  type="date"
                  name="endDate"
                  id="endDate"
                  value={formData.endDate}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>
            </div>

            <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
              <div>
                <label htmlFor="totalCost" className="block text-sm font-medium text-slate-300">
                  Total Cost (₺)
                </label>
                <input
                  type="number"
                  step="0.01"
                  name="totalCost"
                  id="totalCost"
                  value={formData.totalCost}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>

              <div>
                <label htmlFor="quotedPrice" className="block text-sm font-medium text-slate-300">
                  Quoted Price (₺)
                </label>
                <input
                  type="number"
                  step="0.01"
                  name="quotedPrice"
                  id="quotedPrice"
                  value={formData.quotedPrice}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>

              <div>
                <label htmlFor="agreedPrice" className="block text-sm font-medium text-slate-300">
                  Agreed Price (₺)
                </label>
                <input
                  type="number"
                  step="0.01"
                  name="agreedPrice"
                  id="agreedPrice"
                  value={formData.agreedPrice}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>

              <div>
                <label htmlFor="paymentMade" className="block text-sm font-medium text-slate-300">
                  Payment Made (₺)
                </label>
                <input
                  type="number"
                  step="0.01"
                  name="paymentMade"
                  id="paymentMade"
                  value={formData.paymentMade}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                />
              </div>
            </div>

            <div className="grid grid-cols-1 gap-4 sm:grid-cols-3">
              <div>
                <label htmlFor="status" className="block text-sm font-medium text-slate-300">
                  Status
                </label>
                <select
                  name="status"
                  id="status"
                  value={formData.status}
                  onChange={handleChange}
                  className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
                >
                  <option value="PLANNING">Planning</option>
                  <option value="IN_PROGRESS">In Progress</option>
                  <option value="TESTING">Testing</option>
                  <option value="COMPLETED">Completed</option>
                  <option value="CANCELLED">Cancelled</option>
                </select>
              </div>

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
                <label htmlFor="progressPercentage" className="block text-sm font-medium text-slate-300">
                  Progress (%)
                </label>
                <input
                  type="number"
                  min="0"
                  max="100"
                  name="progressPercentage"
                  id="progressPercentage"
                  value={formData.progressPercentage}
                  onChange={handleChange}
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
                {project ? 'Update Project' : 'Create Project'}
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default ProjectForm;
