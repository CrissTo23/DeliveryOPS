import { useState, useEffect } from 'react';
import { useDispatch } from 'react-redux';
import api from '../api/api';
import { updateUser } from '../store/authSlice';
import ErrorMessage from './ErrorMessage';

function ProfileForm({ user }) {
  const dispatch = useDispatch();
  const [form, setForm] = useState({
    firstName: '',
    lastName: '',
    profileImageUrl: '',
  });
  const [errors, setErrors] = useState({});
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    if (user) {
      setForm({
        firstName: user.firstName || '',
        lastName: user.lastName || '',
        profileImageUrl: user.profileImageUrl || '',
      });
    }
  }, [user]);

  const validate = () => {
    const newErrors = {};
    if (!form.firstName) newErrors.firstName = 'First name is required';
    if (!form.lastName) newErrors.lastName = 'Last name is required';
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validate()) return;

    try {
      const response = await api.put('/profile', form);
      dispatch(updateUser(response.data));
      setMessage('Profile updated');
      setError('');
    } catch (err) {
      setError('Error updating profile');
      setMessage('');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="card p-4 shadow-sm">
      <h4 className="mb-3">My Profile</h4>
      <ErrorMessage message={error} />
      {message && <div className="alert alert-success">{message}</div>}

      <div className="mb-3">
        <label className="form-label">First Name</label>
        <input
          className={`form-control ${errors.firstName ? 'is-invalid' : ''}`}
          value={form.firstName}
          onChange={(e) => setForm({ ...form, firstName: e.target.value })}
        />
        {errors.firstName && <div className="invalid-feedback">{errors.firstName}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">Last Name</label>
        <input
          className={`form-control ${errors.lastName ? 'is-invalid' : ''}`}
          value={form.lastName}
          onChange={(e) => setForm({ ...form, lastName: e.target.value })}
        />
        {errors.lastName && <div className="invalid-feedback">{errors.lastName}</div>}
      </div>

      <div className="mb-3">
        <label className="form-label">Profile Image URL (optional)</label>
        <input
          className="form-control"
          value={form.profileImageUrl}
          onChange={(e) => setForm({ ...form, profileImageUrl: e.target.value })}
        />
      </div>

      <button type="submit" className="btn btn-primary">Save</button>
    </form>
  );
}

export default ProfileForm;
