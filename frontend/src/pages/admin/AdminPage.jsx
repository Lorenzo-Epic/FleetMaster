import Table from "../../components/table/Table";
import AdminData from "../../demoData/adminData";

function AdminPage() {
  return (
    <main>
      <h1>Admin</h1>
      <Table columns={AdminData.columns} data={AdminData.data} />
    </main>
  );
}

export default AdminPage;