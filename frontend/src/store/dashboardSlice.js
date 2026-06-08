import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import api from '../api/api';

export const fetchDashboardSummary = createAsyncThunk('dashboard/summary', async () => {
  const response = await api.get('/dashboard/summary');
  return response.data;
});

export const fetchDeliveriesByStatus = createAsyncThunk('dashboard/byStatus', async () => {
  const response = await api.get('/dashboard/deliveries-by-status');
  return response.data;
});

export const fetchDeliveriesByDriver = createAsyncThunk('dashboard/byDriver', async () => {
  const response = await api.get('/dashboard/deliveries-by-driver');
  return response.data;
});

const dashboardSlice = createSlice({
  name: 'dashboard',
  initialState: {
    summary: null,
    byStatus: [],
    byDriver: [],
    loading: false,
    error: null,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchDashboardSummary.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchDashboardSummary.fulfilled, (state, action) => {
        state.loading = false;
        state.summary = action.payload;
      })
      .addCase(fetchDashboardSummary.rejected, (state) => {
        state.loading = false;
        state.error = 'Error loading dashboard';
      })
      .addCase(fetchDeliveriesByStatus.fulfilled, (state, action) => {
        state.byStatus = action.payload;
      })
      .addCase(fetchDeliveriesByDriver.fulfilled, (state, action) => {
        state.byDriver = action.payload;
      });
  },
});

export default dashboardSlice.reducer;
