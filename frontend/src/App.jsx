import Header from "./components/Header";
import Sidebar from "./components/Sidebar";

import PlannerPage from "./pages/planner/PlannerPage";
import AdminPage from "./pages/admin/AdminPage";
import DriverPage from "./pages/driver/DriverPage";
import WarehouseEmployeePage from "./pages/warehouse-employee/WarehouseEmployeePage";

import "./App.css"

function App() {
  return (
    <div className="layout">
      <Sidebar />
      <div className="main-area">
        <Header />
        <PlannerPage />
        <AdminPage />
        <DriverPage />
        <WarehouseEmployeePage />
      </div>
    </div>
  );
}

export default App;