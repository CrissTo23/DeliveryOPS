import { useState } from 'react';
import api from '../api/api';

function DriverForm({ onCreated }) {
  const [form, setForm] = useState({
    userId: '',
    phone: '',
    licenseNumber: '',
  });
  const [errors, setErrors] = useState({});
  const [error, setError] = useState('');

  const validate = () => {
    const newErrors = {};
    if (!form.userId) newErrors.userId = 'User ID is required';
    if (!form.phone) newErrors.phone = 'Phone is required';
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;

    try {
      const response = await api.post('/drivers', {
        userId: Number(form.userId),
        phone: form.phone,
        licenseNumber: form.licenseNumber,
      });
      onCreated(response.data);
      setForm({ userId: '', phone: '', licenseNumber: '' });
      setError('');
    } catch (err) {
      setError(err.response?.data?.message || 'Error creating driver');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="card p-4 shadow-sm mb-4">
      <h5>New Driver</h5>
      {error && <div className="alert alert-danger">{error}</div>}

      <div className="mb-3">
        <label className="form-label">User ID</label>
        <input
          type="number"
          className={`form-control ${errors.userId ? 'is-invalid' : ''}`}
          value={form.userId}
          onChange={(e) => setForm({ ...form, userId: e.target.value })}
        />
        {errors.userId && <div className="invalid-feedback">{errors.userId}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">Phone</label>
        <input
          className={`form-control ${errors.phone ? 'is-invalid' : ''}`}
          value={form.phone}
          onChange={(e) => setForm({ ...form, phone: e.target.value })}
        />
        {errors.phone && <div className="invalid-feedback">{errors.phone}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">License Number</label>
        <input
          className="form-control"
          value={form.licenseNumber}
          onChange={(e) => setForm({ ...form, licenseNumber: e.target.value })}
        />
      </div>

      <button type="submit" className="btn btn-primary">Create Driver</button>
    </form>
  );
}

export default DriverForm;
