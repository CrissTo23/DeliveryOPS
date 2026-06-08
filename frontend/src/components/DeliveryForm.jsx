import { useState, useEffect } from 'react';
import api from '../api/api';

function DeliveryForm({ onCreated }) {
  const [customers, setCustomers] = useState([]);
  const [stores, setStores] = useState([]);
  const [form, setForm] = useState({
    customerId: '',
    storeId: '',
    address: '',
    city: '',
  });
  const [errors, setErrors] = useState({});
  const [error, setError] = useState('');

  useEffect(() => {
    api.get('/customers').then((res) => setCustomers(res.data));
    api.get('/stores').then((res) => setStores(res.data));
  }, []);

  const validate = () => {
    const newErrors = {};
    if (!form.customerId) newErrors.customerId = 'Customer is required';
    if (!form.storeId) newErrors.storeId = 'Store is required';
    if (!form.address) newErrors.address = 'Address is required';
    if (!form.city) newErrors.city = 'City is required';
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;

    try {
      const payload = {
        customerId: Number(form.customerId),
        storeId: Number(form.storeId),
        address: form.address,
        city: form.city,
      };
      await api.post('/deliveries', payload);
      onCreated();
      setForm({ customerId: '', storeId: '', address: '', city: '' });
      setError('');
    } catch (err) {
      setError('Error creating delivery');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="card p-4 shadow-sm mb-4">
      <h5>New Delivery</h5>
      {error && <div className="alert alert-danger">{error}</div>}

      <div className="row">
        <div className="col-md-6 mb-3">
          <label className="form-label">Customer</label>
          <select
            className={`form-select ${errors.customerId ? 'is-invalid' : ''}`}
            value={form.customerId}
            onChange={(e) => setForm({ ...form, customerId: e.target.value })}
          >
            <option value="">Select customer</option>
            {customers.map((c) => (
              <option key={c.id} value={c.id}>{c.name}</option>
            ))}
          </select>
          {errors.customerId && <div className="invalid-feedback">{errors.customerId}</div>}
        </div>

        <div className="col-md-6 mb-3">
          <label className="form-label">Store</label>
          <select
            className={`form-select ${errors.storeId ? 'is-invalid' : ''}`}
            value={form.storeId}
            onChange={(e) => setForm({ ...form, storeId: e.target.value })}
          >
            <option value="">Select store</option>
            {stores.map((s) => (
              <option key={s.id} value={s.id}>{s.name}</option>
            ))}
          </select>
          {errors.storeId && <div className="invalid-feedback">{errors.storeId}</div>}
        </div>

        <div className="col-md-6 mb-3">
          <label className="form-label">Address</label>
          <input
            className={`form-control ${errors.address ? 'is-invalid' : ''}`}
            value={form.address}
            onChange={(e) => setForm({ ...form, address: e.target.value })}
          />
          {errors.address && <div className="invalid-feedback">{errors.address}</div>}
        </div>

        <div className="col-md-6 mb-3">
          <label className="form-label">City</label>
          <input
            className={`form-control ${errors.city ? 'is-invalid' : ''}`}
            value={form.city}
            onChange={(e) => setForm({ ...form, city: e.target.value })}
          />
          {errors.city && <div className="invalid-feedback">{errors.city}</div>}
        </div>
      </div>

      <button type="submit" className="btn btn-primary">Create Delivery</button>
    </form>
  );
}

export default DeliveryForm;
