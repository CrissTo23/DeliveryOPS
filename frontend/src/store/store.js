import { configureStore } from '@reduxjs/toolkit';
import authReducer from './authSlice';
import deliveriesReducer from './deliveriesSlice';
import driversReducer from './driversSlice';
import vehiclesReducer from './vehiclesSlice';
import dashboardReducer from './dashboardSlice';

export const store = configureStore({
  reducer: {
    auth: authReducer,
    deliveries: deliveriesReducer,
    drivers: driversReducer,
    vehicles: vehiclesReducer,
    dashboard: dashboardReducer,
  },
});
