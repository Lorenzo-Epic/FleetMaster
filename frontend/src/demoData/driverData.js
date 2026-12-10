const columns = ["Order", "Pickup", "Delivery", "Departure", "Arrival", "Status"];

const data = [
  {
    id: 1,
    order: "ORD-001",
    pickup: "Emmen",
    delivery: "Amsterdam",
    departure: "08:00",
    arrival: "10:30",
    status: "Completed"
  },
  {
    id: 2,
    order: "ORD-002",
    pickup: "Assen",
    delivery: "Groningen",
    departure: "12:00",
    arrival: "13:00",
    status: "In Progress"
  },
  {
    id: 3,
    order: "ORD-003",
    pickup: "Zwolle",
    delivery: "Utrecht",
    departure: "15:00",
    arrival: "17:00",
    status: "Upcoming"
  }
];

const DriverData = {
    columns: columns,
    data: data
};

export default DriverData;