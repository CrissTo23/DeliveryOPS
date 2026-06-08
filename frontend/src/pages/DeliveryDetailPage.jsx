import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { fetchDeliveryById, updateDeliveryStatus } from '../store/deliveriesSlice';
import api from '../api/api';
import LoadingSpinner from '../components/LoadingSpinner';
import StatusBadge from '../components/StatusBadge';
import ErrorMessage from '../components/ErrorMessage';

function DeliveryDetailPage() {
  const { id } = useParams();
  const dispatch = useDispatch();
  const { current, loading, error } = useSelector((state) => state.deliveries);
  const { roles } = useSelector((state) => state.auth);
  const [weather, setWeather] = useState(null);
  const [weatherError, setWeatherError] = useState('');

  const isDriver = roles.includes('DRIVER') && !roles.includes('ADMIN') && !roles.includes('DISPATCHER');

  useEffect(() => {
    dispatch(fetchDeliveryById(id));
  }, [dispatch, id]);

  useEffect(() => {
    if (current?.latitude && current?.longitude) {
      api.get('/external/weather', {
        params: { latitude: current.latitude, longitude: current.longitude },
      })
        .then((res) => setWeather(res.data))
        .catch(() => setWeatherError('Weather not available'));
    }
  }, [current]);

  const handleStatusChange = (status) => {
    dispatch(updateDeliveryStatus({ id, status }));
  };

  if (loading) return <LoadingSpinner />;

  if (!current) return <ErrorMessage message={error || 'Delivery not found'} />;

  return (
    <div>
      <h2 className="mb-3">Delivery #{current.id}</h2>
      <StatusBadge status={current.status} />

      <div className="card p-4 shadow-sm mt-3">
        <p><strong>Address:</strong> {current.address}, {current.city}</p>
        <p><strong>Customer:</strong> {current.customer?.name} ({current.customer?.phone})</p>
        <p><strong>Store:</strong> {current.store?.name} - {current.store?.city}</p>
        <p><strong>Driver:</strong> {current.driver ? `${current.driver.firstName} ${current.driver.lastName}` : 'Not assigned'}</p>
        <p><strong>Vehicle:</strong> {current.vehicle ? `${current.vehicle.plateNumber} (${current.vehicle.model})` : 'Not assigned'}</p>
        <p><strong>Scheduled:</strong> {current.scheduledDate || '-'}</p>
      </div>

      {weather && (
        <div className="card p-3 shadow-sm mt-3">
          <h5>Weather at destination</h5>
          <p>{weather.description} - {weather.temperature}°C, wind {weather.windSpeed} km/h</p>
        </div>
      )}
      {weatherError && <p className="text-muted mt-2">{weatherError}</p>}

      {isDriver && (
        <div className="mt-3">
          <h5>Update status</h5>
          <div className="btn-group">
            <button className="btn btn-outline-warning btn-sm" onClick={() => handleStatusChange('IN_PROGRESS')}>In Progress</button>
            <button className="btn btn-outline-success btn-sm" onClick={() => handleStatusChange('COMPLETED')}>Completed</button>
          </div>
        </div>
      )}

      {current.tasks?.length > 0 && (
        <div className="card p-3 shadow-sm mt-3">
          <h5>Tasks</h5>
          <ul className="list-group list-group-flush">
            {current.tasks.map((task) => (
              <li key={task.id} className="list-group-item">
                <strong>{task.title}</strong> ({task.taskType}) - {task.status}
                {task.description && <div className="small text-muted">{task.description}</div>}
              </li>
            ))}
          </ul>
        </div>
      )}

      {current.notes?.length > 0 && (
        <div className="card p-3 shadow-sm mt-3">
          <h5>Notes</h5>
          <ul className="list-group list-group-flush">
            {current.notes.map((note) => (
              <li key={note.id} className="list-group-item">{note.content}</li>
            ))}
          </ul>
        </div>
      )}
    </div>
  );
}

export default DeliveryDetailPage;
