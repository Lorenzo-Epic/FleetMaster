import "./Header.css";

function Header() {
  return (
    <header>
      <div className="userName">Name</div>
      <div className="location">Location</div>
      <div className="logout-container">
        <button className="logout">Log Out</button>
      </div>
    </header>
  );
}

export default Header;