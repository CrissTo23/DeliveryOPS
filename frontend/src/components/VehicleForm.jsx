import { useState } from 'react';
import api from '../api/api';

function VehicleForm({ onCreated }) {
  const [form, setForm] = useState({
    plateNumber: '',
    model: '',
    capacityKg: '',
  });
  const [errors, setErrors] = useState({});
  const [error, setError] = useState('');

  const validate = () => {
    const newErrors = {};
    if (!form.plateNumber) newErrors.plateNumber = 'Plate number is required';
    if (!form.model) newErrors.model = 'Model is required';
    if (!form.capacityKg || Number(form.capacityKg) <= 0) {
      newErrors.capacityKg = 'Capacity must be greater than 0';
    }
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;

    try {
      const response = await api.post('/vehicles', {
        plateNumber: form.plateNumber,
        model: form.model,
        capacityKg: Number(form.capacityKg),
      });
      onCreated(response.data);
      setForm({ plateNumber: '', model: '', capacityKg: '' });
      setError('');
    } catch (err) {
      setError('Error creating vehicle');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="card p-4 shadow-sm mb-4">
      <h5>New Vehicle</h5>
      {error && <div className="alert alert-danger">{error}</div>}

      <div className="mb-3">
        <label className="form-label">Plate Number</label>
        <input
          className={`form-control ${errors.plateNumber ? 'is-invalid' : ''}`}
          value={form.plateNumber}
          onChange={(e) => setForm({ ...form, plateNumber: e.target.value })}
        />
        {errors.plateNumber && <div className="invalid-feedback">{errors.plateNumber}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">Model</label>
        <input
          className={`form-control ${errors.model ? 'is-invalid' : ''}`}
          value={form.model}
          onChange={(e) => setForm({ ...form, model: e.target.value })}
        />
        {errors.model && <div className="invalid-feedback">{errors.model}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">Capacity (kg)</label>
        <input
          type="number"
          className={`form-control ${errors.capacityKg ? 'is-invalid' : ''}`}
          value={form.capacityKg}
          onChange={(e) => setForm({ ...form, capacityKg: e.target.value })}
        />
        {errors.capacityKg && <div className="invalid-feedback">{errors.capacityKg}</div>}
      </div>

      <button type="submit" className="btn btn-primary">Create Vehicle</button>
    </form>
  );
}

export default VehicleForm;
