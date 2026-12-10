import Table from "../../components/table/Table";
import PlannerData from "../../demoData/plannerData";

function PlannerPage() {
  return (
    <main>
      <h1>Planner</h1>
      <Table columns={PlannerData.columns} data={PlannerData.data} />
    </main>
  );
}

export default PlannerPage;