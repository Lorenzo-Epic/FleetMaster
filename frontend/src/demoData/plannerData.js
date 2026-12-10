const columns = ["Order", "Pickup", "Delivery", "Driver", "Vehicle", "Status"];

const data = [
  {
    id: 1,
    order: "ORD-001",
    pickup: "Emmen",
    delivery: "Amsterdam",
    driver: "John Smith",
    vehicle: "TRK-01",
    status: "Completed"
  },
  {
    id: 2,
    order: "ORD-002",
    pickup: "Assen",
    delivery: "Groningen",
    driver: "Mike Johnson",
    vehicle: "TRK-02",
    status: "In progress"
  },
  {
    id: 3,
    order: "ORD-003",
    pickup: "Zwolle",
    delivery: "Utrecht",
    driver: "David Brown",
    vehicle: "TRK-03",
    status: "Planned"
  }
];

const PlannerData = {
    columns: columns,
    data: data
};

export default PlannerData;