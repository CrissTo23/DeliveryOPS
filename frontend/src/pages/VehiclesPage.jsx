import { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchVehicles } from '../store/vehiclesSlice';
import VehicleForm from '../components/VehicleForm';
import LoadingSpinner from '../components/LoadingSpinner';
import StatusBadge from '../components/StatusBadge';
import ErrorMessage from '../components/ErrorMessage';

function VehiclesPage() {
  const dispatch = useDispatch();
  const { list, loading, error } = useSelector((state) => state.vehicles);

  useEffect(() => {
    dispatch(fetchVehicles());
  }, [dispatch]);

  const reload = () => dispatch(fetchVehicles());

  return (
    <div>
      <h2 className="mb-4">Vehicles</h2>
      <VehicleForm onCreated={reload} />
      <ErrorMessage message={error} />
      {loading ? <LoadingSpinner /> : (
        <table className="table table-hover">
          <thead>
            <tr>
              <th>ID</th>
              <th>Plate</th>
              <th>Model</th>
              <th>Capacity (kg)</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            {list.map((v) => (
              <tr key={v.id}>
                <td>{v.id}</td>
                <td>{v.plateNumber}</td>
                <td>{v.model}</td>
                <td>{v.capacityKg}</td>
                <td><StatusBadge status={v.status} /></td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default VehiclesPage;
