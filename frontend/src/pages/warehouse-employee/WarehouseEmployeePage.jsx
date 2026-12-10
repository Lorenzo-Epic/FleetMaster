import Table from "../../components/table/Table";
import WarehouseEmployeeData from "../../demoData/warehouseEmployeeData";

function WarehouseEmployeePage() {
  return (
    <main>
      <h1>WarehouseEmployee</h1>
      <Table columns={WarehouseEmployeeData.columns} data={WarehouseEmployeeData.data} />
    </main>
  );
}

export default WarehouseEmployeePage;