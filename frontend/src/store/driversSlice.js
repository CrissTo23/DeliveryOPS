import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import api from '../api/api';

export const fetchDrivers = createAsyncThunk('drivers/fetchAll', async () => {
  const response = await api.get('/drivers');
  return response.data;
});

const driversSlice = createSlice({
  name: 'drivers',
  initialState: {
    list: [],
    loading: false,
    error: null,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchDrivers.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchDrivers.fulfilled, (state, action) => {
        state.loading = false;
        state.list = action.payload;
      })
      .addCase(fetchDrivers.rejected, (state) => {
        state.loading = false;
        state.error = 'Error loading drivers';
      });
  },
});

export default driversSlice.reducer;
