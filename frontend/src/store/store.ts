import { configureStore } from '@reduxjs/toolkit';
import companySlice from './slices/companySlice';
import projectSlice from './slices/projectSlice';
import taskSlice from './slices/taskSlice';
import dashboardSlice from './slices/dashboardSlice';

export const store = configureStore({
  reducer: {
    companies: companySlice,
    projects: projectSlice,
    tasks: taskSlice,
    dashboard: dashboardSlice,
  },
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;
