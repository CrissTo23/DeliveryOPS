import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import api from '../api/api';

export const fetchVehicles = createAsyncThunk('vehicles/fetchAll', async () => {
  const response = await api.get('/vehicles');
  return response.data;
});

const vehiclesSlice = createSlice({
  name: 'vehicles',
  initialState: {
    list: [],
    loading: false,
    error: null,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchVehicles.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchVehicles.fulfilled, (state, action) => {
        state.loading = false;
        state.list = action.payload;
      })
      .addCase(fetchVehicles.rejected, (state) => {
        state.loading = false;
        state.error = 'Error loading vehicles';
      });
  },
});

export default vehiclesSlice.reducer;
