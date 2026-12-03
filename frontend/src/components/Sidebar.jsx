import "./Sidebar.css"

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="companyName">FleetFinder Logistics.</div>
      <nav>
        <ul>
          <li><button>One</button></li>
          <li><button>Two</button></li>
          <li><button>Three</button></li>
        </ul>
      </nav>
    </aside>
  );
}

export default Sidebar;