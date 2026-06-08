import { useSelector } from 'react-redux';
import ProfileForm from '../components/ProfileForm';

function ProfilePage() {
  const user = useSelector((state) => state.auth.user);

  return (
    <div className="row justify-content-center">
      <div className="col-md-6">
        <ProfileForm user={user} />
        {user && (
          <div className="card p-3 mt-3 shadow-sm">
            <p><strong>Email:</strong> {user.email}</p>
            <p><strong>Roles:</strong> {user.roles?.join(', ')}</p>
          </div>
        )}
      </div>
    </div>
  );
}

export default ProfilePage;
