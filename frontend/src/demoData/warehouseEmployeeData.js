const columns = ["Order", "Type", "Pickup", "Delivery", "Status"];

const data = [
  {
    id: 1,
    order: "ORD-001",
    type: "Electronics",
    pickup: "Emmen",
    delivery: "Amsterdam",
    status: "Loaded"
  },
  {
    id: 2,
    order: "ORD-002",
    type: "Furniture",
    pickup: "Assen",
    delivery: "Groningen",
    status: "Waiting for loading"
  },
  {
    id: 3,
    order: "ORD-003",
    type: "Food",
    pickup: "Emmen",
    delivery: "Zwolle",
    status: "Unloaded"
  }
];

const WarehouseEmployeeData = {
    columns: columns,
    data: data
};

export default WarehouseEmployeeData;