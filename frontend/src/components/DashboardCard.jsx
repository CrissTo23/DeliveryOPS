function DashboardCard({ title, value }) {
  return (
    <div className="col-md-4 mb-3">
      <div className="card shadow-sm">
        <div className="card-body">
          <h6 className="text-muted">{title}</h6>
          <h3 className="mb-0">{value}</h3>
        </div>
      </div>
    </div>
  );
}

export default DashboardCard;
