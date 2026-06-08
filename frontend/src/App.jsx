import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './components/Navbar';
import ProtectedRoute from './components/ProtectedRoute';
import RoleRoute from './components/RoleRoute';
import HomePage from './pages/HomePage';
import LoginPage from './pages/LoginPage';
import DashboardPage from './pages/DashboardPage';
import DeliveriesPage from './pages/DeliveriesPage';
import DeliveryDetailPage from './pages/DeliveryDetailPage';
import DriversPage from './pages/DriversPage';
import VehiclesPage from './pages/VehiclesPage';
import ProfilePage from './pages/ProfilePage';
import './styles/app.css';

function App() {
  return (
    <BrowserRouter>
      <Navbar />
      <div className="container pb-5">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/dashboard" element={
            <ProtectedRoute>
              <RoleRoute allowedRoles={['ADMIN', 'DISPATCHER']}>
                <DashboardPage />
              </RoleRoute>
            </ProtectedRoute>
          } />
          <Route path="/deliveries" element={
            <ProtectedRoute><DeliveriesPage /></ProtectedRoute>
          } />
          <Route path="/deliveries/:id" element={
            <ProtectedRoute><DeliveryDetailPage /></ProtectedRoute>
          } />
          <Route path="/drivers" element={
            <ProtectedRoute>
              <RoleRoute allowedRoles={['ADMIN', 'DISPATCHER']}>
                <DriversPage />
              </RoleRoute>
            </ProtectedRoute>
          } />
          <Route path="/vehicles" element={
            <ProtectedRoute>
              <RoleRoute allowedRoles={['ADMIN', 'DISPATCHER']}>
                <VehiclesPage />
              </RoleRoute>
            </ProtectedRoute>
          } />
          <Route path="/profile" element={
            <ProtectedRoute><ProfilePage /></ProtectedRoute>
          } />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </div>
    </BrowserRouter>
  );
}

export default App;
