import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { AppDispatch, RootState } from '../store/store';
import { fetchCompanies, createCompany, updateCompany, deleteCompany } from '../store/slices/companySlice';
import CompanyList from '../components/Companies/CompanyList';
import CompanyForm from '../components/Companies/CompanyForm';
import { PlusIcon } from '@heroicons/react/24/outline';

const Companies: React.FC = () => {
  const dispatch = useDispatch<AppDispatch>();
  const { companies, loading, error } = useSelector((state: RootState) => state.companies);
  const [showForm, setShowForm] = useState(false);
  const [editingCompany, setEditingCompany] = useState(null);

  useEffect(() => {
    dispatch(fetchCompanies());
  }, [dispatch]);

  const handleCreateCompany = async (id: number | null, companyData: any) => {
    await dispatch(createCompany(companyData));
    setShowForm(false);
  };

  const handleUpdateCompany = async (id: number | null, companyData: any) => {
    if (id) {
      await dispatch(updateCompany({ id, company: companyData }));
      setEditingCompany(null);
    }
  };

  const handleDeleteCompany = async (id: number) => {
    if (window.confirm('Are you sure you want to delete this company?')) {
      await dispatch(deleteCompany(id));
    }
  };

  const handleEditCompany = (company: any) => {
    setEditingCompany(company);
    setShowForm(true);
  };

  const handleCloseForm = () => {
    setShowForm(false);
    setEditingCompany(null);
  };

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
          <h1 className="text-2xl font-bold text-white">Companies</h1>
          <p className="mt-1 text-sm text-slate-400">
            Manage your client companies and their information
          </p>
        </div>
        <div className="mt-4 sm:mt-0 sm:ml-16 sm:flex-none">
          <button
            type="button"
            onClick={() => setShowForm(true)}
            className="inline-flex items-center justify-center rounded-lg border border-transparent bg-gradient-to-r from-blue-500 to-purple-500 px-4 py-2 text-sm font-medium text-white shadow-lg hover:from-blue-600 hover:to-purple-600 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 focus:ring-offset-slate-900 sm:w-auto transition-all duration-200"
          >
            <PlusIcon className="-ml-1 mr-2 h-5 w-5" aria-hidden="true" />
            Add Company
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
        <CompanyForm
          company={editingCompany}
          onSubmit={editingCompany ? handleUpdateCompany : handleCreateCompany}
          onCancel={handleCloseForm}
        />
      )}

      <CompanyList
        companies={companies}
        onEdit={handleEditCompany}
        onDelete={handleDeleteCompany}
      />
    </div>
  );
};

export default Companies;
