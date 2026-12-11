import "./Header.css";

function Header({ name, role, location }) {
  return (
    <header>
      <div className="userName">{name}</div>
      <div className="userRole">{role}</div>
      <div className="location">{location}</div>
      <div className="logout-container">
        <button className="logout">Log Out</button>
      </div>
    </header>
  );
}

export default Header;