import React, { useState, useEffect } from 'react';
import { Company } from '../../types/Company';
import { XMarkIcon } from '@heroicons/react/24/outline';

interface CompanyFormProps {
  company?: Company | null;
  onSubmit: (id: number | null, companyData: any) => void;
  onCancel: () => void;
}

const CompanyForm: React.FC<CompanyFormProps> = ({ company, onSubmit, onCancel }) => {
  const [formData, setFormData] = useState({
    name: '',
    contactPerson: '',
    email: '',
    phone: '',
    address: '',
    website: '',
    taxNumber: '',
    notes: '',
    status: 'ACTIVE' as 'ACTIVE' | 'INACTIVE' | 'POTENTIAL',
  });

  useEffect(() => {
    if (company) {
      setFormData({
        name: company.name,
        contactPerson: company.contactPerson || '',
        email: company.email || '',
        phone: company.phone || '',
        address: company.address || '',
        website: company.website || '',
        taxNumber: company.taxNumber || '',
        notes: company.notes || '',
        status: company.status,
      });
    }
  }, [company]);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    
    // Basic validation
    if (!formData.name.trim()) {
      alert('Company name is required');
      return;
    }

    if (company) {
      onSubmit(company.id, formData);
    } else {
      onSubmit(null, formData);
    }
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
              {company ? 'Edit Company' : 'Add New Company'}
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
              <label htmlFor="name" className="block text-sm font-medium text-slate-300">
                Company Name *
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
              <label htmlFor="contactPerson" className="block text-sm font-medium text-slate-300">
                Contact Person
              </label>
              <input
                type="text"
                name="contactPerson"
                id="contactPerson"
                value={formData.contactPerson}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="email" className="block text-sm font-medium text-white">
                Email
              </label>
              <input
                type="email"
                name="email"
                id="email"
                value={formData.email}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="phone" className="block text-sm font-medium text-white">
                Phone
              </label>
              <input
                type="tel"
                name="phone"
                id="phone"
                value={formData.phone}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="website" className="block text-sm font-medium text-white">
                Website
              </label>
              <input
                type="url"
                name="website"
                id="website"
                value={formData.website}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="address" className="block text-sm font-medium text-white">
                Address
              </label>
              <textarea
                name="address"
                id="address"
                rows={3}
                value={formData.address}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="taxNumber" className="block text-sm font-medium text-white">
                Tax Number
              </label>
              <input
                type="text"
                name="taxNumber"
                id="taxNumber"
                value={formData.taxNumber}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
            </div>

            <div>
              <label htmlFor="status" className="block text-sm font-medium text-white">
                Status
              </label>
              <select
                name="status"
                id="status"
                value={formData.status}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              >
                <option value="ACTIVE">Active</option>
                <option value="INACTIVE">Inactive</option>
                <option value="POTENTIAL">Potential</option>
              </select>
            </div>

            <div>
              <label htmlFor="notes" className="block text-sm font-medium text-white">
                Notes
              </label>
              <textarea
                name="notes"
                id="notes"
                rows={3}
                value={formData.notes}
                onChange={handleChange}
                className="mt-1 block w-full px-4 py-3 rounded-lg border border-slate-600 bg-slate-700 text-white shadow-sm focus:border-blue-500 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-800 sm:text-sm"
              />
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
                {company ? 'Update Company' : 'Create Company'}
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default CompanyForm;
