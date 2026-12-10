import Header from "./components/header/Header";
import Sidebar from "./components/sidebar/Sidebar";

import AdminPage from "./pages/admin/AdminPage";
import DriverPage from "./pages/driver/DriverPage";
import PlannerPage from "./pages/planner/PlannerPage";
import WarehouseEmployeePage from "./pages/warehouse-employee/WarehouseEmployeePage";

import "./App.css"

// Static currently - will be integrated later
const users = {
  admin : {
    name: "John Smith1",
    role: "Admin",
    location: "Brescia"
  },
  warehouseEmployee: {
    name: "John Smith2",
    role: "Warehouse Employee",
    location: "Sao Paulo",
  },
  driver: {
    name: "John Smith3",
    role: "Driver",
    location: "Blantyre"
  },
  planner: {
    name: "John Smith4",
    role: "Planner",
    location: "Budapest"
  }
}

function App() {
  const currentUser = users.admin;

  let currentPage;

  switch (currentUser.role) {
    case "Admin":
      currentPage=<AdminPage />;
      break;
    
    case "Warehouse Employee":
      currentPage = <WarehouseEmployeePage />;
      break;

    case "Driver":
      currentPage = <DriverPage />;
      break;

    case "Planner":
      currentPage = <PlannerPage />;
      break;
  }

  return (
    <div className="layout">
      <Sidebar />
      <div className="main-area">
        <Header
          name={currentUser.name}
          role={currentUser.role}
          location={currentUser.location}
        />

        {currentPage}
      </div>
    </div>
  );
}

export default App;