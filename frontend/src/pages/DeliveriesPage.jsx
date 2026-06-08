import { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchDeliveries } from '../store/deliveriesSlice';
import { fetchDrivers } from '../store/driversSlice';
import DeliveryTable from '../components/DeliveryTable';
import DeliveryForm from '../components/DeliveryForm';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorMessage from '../components/ErrorMessage';

function DeliveriesPage() {
  const dispatch = useDispatch();
  const { list, loading, error, page, totalPages } = useSelector((state) => state.deliveries);
  const { roles } = useSelector((state) => state.auth);
  const drivers = useSelector((state) => state.drivers.list);

  const [statusFilter, setStatusFilter] = useState('');
  const [driverFilter, setDriverFilter] = useState('');
  const [currentPage, setCurrentPage] = useState(0);

  const canManage = roles.includes('ADMIN') || roles.includes('DISPATCHER');

  const loadDeliveries = () => {
    const params = { page: currentPage, size: 10 };
    if (statusFilter) params.status = statusFilter;
    if (driverFilter) params.driverId = driverFilter;
    dispatch(fetchDeliveries(params));
  };

  useEffect(() => {
    if (canManage) dispatch(fetchDrivers());
  }, [dispatch, canManage]);

  useEffect(() => {
    loadDeliveries();
  }, [currentPage, statusFilter, driverFilter]);

  return (
    <div>
      <h2 className="mb-4">{canManage ? 'Deliveries' : 'My Deliveries'}</h2>

      {canManage && <DeliveryForm onCreated={loadDeliveries} />}

      {canManage && (
        <div className="card p-3 shadow-sm mb-3">
          <div className="row g-2">
            <div className="col-md-4">
              <select
                className="form-select"
                value={statusFilter}
                onChange={(e) => { setStatusFilter(e.target.value); setCurrentPage(0); }}
              >
                <option value="">All statuses</option>
                <option value="CREATED">CREATED</option>
                <option value="ASSIGNED">ASSIGNED</option>
                <option value="IN_PROGRESS">IN_PROGRESS</option>
                <option value="COMPLETED">COMPLETED</option>
                <option value="CANCELLED">CANCELLED</option>
              </select>
            </div>
            <div className="col-md-4">
              <select
                className="form-select"
                value={driverFilter}
                onChange={(e) => { setDriverFilter(e.target.value); setCurrentPage(0); }}
              >
                <option value="">All drivers</option>
                {drivers.map((d) => (
                  <option key={d.id} value={d.id}>{d.firstName} {d.lastName}</option>
                ))}
              </select>
            </div>
          </div>
        </div>
      )}

      <ErrorMessage message={error} />
      {loading ? <LoadingSpinner /> : <DeliveryTable deliveries={list} />}

      <div className="d-flex justify-content-between mt-3">
        <button
          className="btn btn-outline-secondary btn-sm"
          disabled={currentPage === 0}
          onClick={() => setCurrentPage((p) => p - 1)}
        >
          Previous
        </button>
        <span>Page {page + 1} of {totalPages || 1}</span>
        <button
          className="btn btn-outline-secondary btn-sm"
          disabled={currentPage >= totalPages - 1}
          onClick={() => setCurrentPage((p) => p + 1)}
        >
          Next
        </button>
      </div>
    </div>
  );
}

export default DeliveriesPage;
