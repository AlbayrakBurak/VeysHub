import React, { useState, useEffect } from 'react';
import { Link, useLocation } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { AppDispatch, RootState } from '../../store/store';
import { fetchCompanies } from '../../store/slices/companySlice';
import {
  HomeIcon,
  BuildingOfficeIcon,
  FolderIcon,
  ClipboardDocumentListIcon,
  ChevronDownIcon,
  ChevronRightIcon,
} from '@heroicons/react/24/outline';

const navigation = [
  { name: 'Dashboard', href: '/', icon: HomeIcon },
  { name: 'Companies', href: '/companies', icon: BuildingOfficeIcon },
  { name: 'Projects', href: '/projects', icon: FolderIcon },
];

const Sidebar: React.FC = () => {
  const location = useLocation();
  const dispatch = useDispatch<AppDispatch>();
  const { companies } = useSelector((state: RootState) => state.companies);
  const [kanbanExpanded, setKanbanExpanded] = useState(false);

  useEffect(() => {
    dispatch(fetchCompanies());
  }, [dispatch]);

  const isKanbanActive = location.pathname.startsWith('/kanban');

  return (
    <div className="hidden lg:fixed lg:inset-y-0 lg:z-50 lg:flex lg:w-64 lg:flex-col">
      <div className="flex grow flex-col gap-y-5 overflow-y-auto bg-slate-900/95 backdrop-blur-sm px-6 pb-4 shadow-2xl border-r border-slate-800">
        <div className="flex h-16 shrink-0 items-center">
          <h1 className="text-xl font-bold text-white bg-gradient-to-r from-blue-400 to-purple-400 bg-clip-text text-transparent">
            VeysHub
          </h1>
        </div>
        <nav className="flex flex-1 flex-col">
          <ul className="flex flex-1 flex-col gap-y-7">
            <li>
              <ul className="-mx-2 space-y-1">
                {navigation.map((item) => {
                  const isActive = location.pathname === item.href;
                  return (
                    <li key={item.name}>
                      <Link
                        to={item.href}
                        className={`${
                          isActive
                            ? 'bg-gradient-to-r from-blue-500/20 to-purple-500/20 text-white border border-blue-400/30'
                            : 'text-slate-300 hover:text-white hover:bg-slate-800/50 hover:border-slate-700'
                        } group flex gap-x-3 rounded-lg p-3 text-sm font-medium leading-6 transition-all duration-200 border border-transparent`}
                      >
                        <item.icon
                          className={`${
                            isActive ? 'text-blue-400' : 'text-slate-400 group-hover:text-white'
                          } h-6 w-6 shrink-0 transition-colors duration-200`}
                          aria-hidden="true"
                        />
                        {item.name}
                      </Link>
                    </li>
                  );
                })}
                
                {/* Kanban with Company Submenu */}
                <li>
                  <button
                    onClick={() => setKanbanExpanded(!kanbanExpanded)}
                    className={`${
                      isKanbanActive
                        ? 'bg-gradient-to-r from-blue-500/20 to-purple-500/20 text-white border border-blue-400/30'
                        : 'text-slate-300 hover:text-white hover:bg-slate-800/50 hover:border-slate-700'
                    } group flex gap-x-3 rounded-lg p-3 text-sm font-medium leading-6 transition-all duration-200 border border-transparent w-full justify-between`}
                  >
                    <div className="flex gap-x-3">
                      <ClipboardDocumentListIcon
                        className={`${
                          isKanbanActive ? 'text-blue-400' : 'text-slate-400 group-hover:text-white'
                        } h-6 w-6 shrink-0 transition-colors duration-200`}
                        aria-hidden="true"
                      />
                      Kanban
                    </div>
                    {kanbanExpanded ? (
                      <ChevronDownIcon className="h-4 w-4 text-slate-400" />
                    ) : (
                      <ChevronRightIcon className="h-4 w-4 text-slate-400" />
                    )}
                  </button>
                  
                  {kanbanExpanded && (
                    <ul className="ml-6 mt-2 space-y-1">
                      {companies.map((company) => (
                        <li key={company.id}>
                          <Link
                            to={`/kanban/${company.id}`}
                            className={`${
                              location.pathname === `/kanban/${company.id}`
                                ? 'bg-gradient-to-r from-blue-500/10 to-purple-500/10 text-blue-400 border border-blue-400/20'
                                : 'text-slate-400 hover:text-white hover:bg-slate-800/30'
                            } group flex gap-x-3 rounded-lg p-2 text-xs font-medium leading-6 transition-all duration-200 border border-transparent`}
                          >
                            <BuildingOfficeIcon
                              className={`${
                                location.pathname === `/kanban/${company.id}` ? 'text-blue-400' : 'text-slate-500 group-hover:text-slate-300'
                              } h-4 w-4 shrink-0 transition-colors duration-200`}
                              aria-hidden="true"
                            />
                            {company.name}
                          </Link>
                        </li>
                      ))}
                    </ul>
                  )}
                </li>
              </ul>
            </li>
          </ul>
        </nav>
      </div>
    </div>
  );
};

export default Sidebar;
