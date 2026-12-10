import Table from "../../components/table/Table";
import DriverData from "../../demoData/driverData";

function DriverPage() {
  return (
    <main>
      <h1>Driver</h1>
      <Table columns={DriverData.columns} data={DriverData.data} />
    </main>
  );
}

export default DriverPage;