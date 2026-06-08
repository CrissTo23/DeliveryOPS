import { Link } from 'react-router-dom';
import StatusBadge from './StatusBadge';

function DeliveryTable({ deliveries }) {
  return (
    <table className="table table-hover">
      <thead>
        <tr>
          <th>ID</th>
          <th>Customer</th>
          <th>Address</th>
          <th>Driver</th>
          <th>Status</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        {deliveries.map((d) => (
          <tr key={d.id}>
            <td>{d.id}</td>
            <td>{d.customer?.name}</td>
            <td>{d.address}, {d.city}</td>
            <td>{d.driver ? `${d.driver.firstName} ${d.driver.lastName}` : '-'}</td>
            <td><StatusBadge status={d.status} /></td>
            <td>
              <Link to={`/deliveries/${d.id}`} className="btn btn-sm btn-outline-primary">
                View
              </Link>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}

export default DeliveryTable;
