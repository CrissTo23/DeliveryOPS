import { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchDrivers } from '../store/driversSlice';
import DriverForm from '../components/DriverForm';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorMessage from '../components/ErrorMessage';

function DriversPage() {
  const dispatch = useDispatch();
  const { list, loading, error } = useSelector((state) => state.drivers);

  useEffect(() => {
    dispatch(fetchDrivers());
  }, [dispatch]);

  const reload = () => dispatch(fetchDrivers());

  return (
    <div>
      <h2 className="mb-4">Drivers</h2>
      <DriverForm onCreated={reload} />
      <ErrorMessage message={error} />
      {loading ? <LoadingSpinner /> : (
        <table className="table table-hover">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>Phone</th>
              <th>License</th>
              <th>Active</th>
            </tr>
          </thead>
          <tbody>
            {list.map((d) => (
              <tr key={d.id}>
                <td>{d.id}</td>
                <td>{d.firstName} {d.lastName}</td>
                <td>{d.email}</td>
                <td>{d.phone}</td>
                <td>{d.licenseNumber}</td>
                <td>{d.active ? 'Yes' : 'No'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default DriversPage;
