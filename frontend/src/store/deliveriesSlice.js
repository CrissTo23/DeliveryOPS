import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import api from '../api/api';

export const fetchDeliveries = createAsyncThunk('deliveries/fetchAll', async (params = {}) => {
  const response = await api.get('/deliveries', { params });
  return response.data;
});

export const fetchDeliveryById = createAsyncThunk('deliveries/fetchById', async (id) => {
  const response = await api.get(`/deliveries/${id}`);
  return response.data;
});

export const updateDeliveryStatus = createAsyncThunk('deliveries/updateStatus', async ({ id, status }) => {
  const response = await api.patch(`/deliveries/${id}/status`, { status });
  return response.data;
});

const deliveriesSlice = createSlice({
  name: 'deliveries',
  initialState: {
    list: [],
    current: null,
    page: 0,
    totalPages: 0,
    loading: false,
    error: null,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchDeliveries.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchDeliveries.fulfilled, (state, action) => {
        state.loading = false;
        state.list = action.payload.content;
        state.page = action.payload.page;
        state.totalPages = action.payload.totalPages;
      })
      .addCase(fetchDeliveries.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message;
      })
      .addCase(fetchDeliveryById.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchDeliveryById.fulfilled, (state, action) => {
        state.loading = false;
        state.current = action.payload;
      })
      .addCase(fetchDeliveryById.rejected, (state) => {
        state.loading = false;
        state.error = 'Error loading delivery';
      })
      .addCase(updateDeliveryStatus.fulfilled, (state, action) => {
        state.current = action.payload;
      });
  },
});

export default deliveriesSlice.reducer;
