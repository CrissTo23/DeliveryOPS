import { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import {
  fetchDashboardSummary,
  fetchDeliveriesByStatus,
  fetchDeliveriesByDriver,
} from '../store/dashboardSlice';
import DashboardCard from '../components/DashboardCard';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorMessage from '../components/ErrorMessage';

function DashboardPage() {
  const dispatch = useDispatch();
  const { summary, byStatus, byDriver, loading, error } = useSelector((state) => state.dashboard);

  useEffect(() => {
    dispatch(fetchDashboardSummary());
    dispatch(fetchDeliveriesByStatus());
    dispatch(fetchDeliveriesByDriver());
  }, [dispatch]);

  if (loading && !summary) return <LoadingSpinner />;

  return (
    <div>
      <h2 className="mb-4">Dashboard</h2>
      <ErrorMessage message={error} />

      {summary && (
        <div className="row">
          <DashboardCard title="Total Deliveries" value={summary.totalDeliveries} />
          <DashboardCard title="Pending" value={summary.pendingDeliveries} />
          <DashboardCard title="Completed" value={summary.completedDeliveries} />
          <DashboardCard title="Drivers" value={summary.totalDrivers} />
          <DashboardCard title="Vehicles" value={summary.totalVehicles} />
          <DashboardCard title="Customers" value={summary.totalCustomers} />
        </div>
      )}

      <div className="row mt-4">
        <div className="col-md-6">
          <div className="card p-3 shadow-sm">
            <h5>Deliveries by Status</h5>
            <ul className="list-group list-group-flush">
              {byStatus.map((item) => (
                <li key={item.status} className="list-group-item d-flex justify-content-between">
                  <span>{item.status}</span>
                  <strong>{item.count}</strong>
                </li>
              ))}
            </ul>
          </div>
        </div>
        <div className="col-md-6">
          <div className="card p-3 shadow-sm">
            <h5>Deliveries by Driver</h5>
            <ul className="list-group list-group-flush">
              {byDriver.map((item) => (
                <li key={item.driverId} className="list-group-item d-flex justify-content-between">
                  <span>{item.driverName}</span>
                  <strong>{item.count}</strong>
                </li>
              ))}
            </ul>
          </div>
        </div>
      </div>
    </div>
  );
}

export default DashboardPage;
