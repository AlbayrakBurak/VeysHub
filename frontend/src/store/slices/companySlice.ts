import { createSlice, createAsyncThunk, PayloadAction } from '@reduxjs/toolkit';
import { Company } from '../../types/Company';
import * as companyApi from '../../services/companyService';

interface CompanyState {
  companies: Company[];
  loading: boolean;
  error: string | null;
}

const initialState: CompanyState = {
  companies: [],
  loading: false,
  error: null,
};

// Async thunks
export const fetchCompanies = createAsyncThunk(
  'companies/fetchCompanies',
  async () => {
    const response = await companyApi.getCompanies();
    return response.data;
  }
);

export const createCompany = createAsyncThunk(
  'companies/createCompany',
  async (company: Omit<Company, 'id' | 'createdAt' | 'updatedAt'>) => {
    const response = await companyApi.createCompany(company);
    return response.data;
  }
);

export const updateCompany = createAsyncThunk(
  'companies/updateCompany',
  async ({ id, company }: { id: number; company: Partial<Company> }) => {
    const response = await companyApi.updateCompany(id, company);
    return response.data;
  }
);

export const deleteCompany = createAsyncThunk(
  'companies/deleteCompany',
  async (id: number) => {
    await companyApi.deleteCompany(id);
    return id;
  }
);

const companySlice = createSlice({
  name: 'companies',
  initialState,
  reducers: {
    clearError: (state) => {
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    builder
      // Fetch companies
      .addCase(fetchCompanies.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchCompanies.fulfilled, (state, action: PayloadAction<Company[]>) => {
        state.loading = false;
        state.companies = action.payload;
      })
      .addCase(fetchCompanies.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message || 'Failed to fetch companies';
      })
      // Create company
      .addCase(createCompany.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(createCompany.fulfilled, (state, action: PayloadAction<Company>) => {
        state.loading = false;
        state.companies.push(action.payload);
      })
      .addCase(createCompany.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message || 'Failed to create company';
      })
      // Update company
      .addCase(updateCompany.fulfilled, (state, action: PayloadAction<Company>) => {
        const index = state.companies.findIndex(company => company.id === action.payload.id);
        if (index !== -1) {
          state.companies[index] = action.payload;
        }
      })
      // Delete company
      .addCase(deleteCompany.fulfilled, (state, action: PayloadAction<number>) => {
        state.companies = state.companies.filter(company => company.id !== action.payload);
      });
  },
});

export const { clearError } = companySlice.actions;
export default companySlice.reducer;
