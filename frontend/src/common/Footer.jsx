const Footer = () => {
  return (
    <footer className="footer">
      <div className="footer-container">
        
        {/* Brand */}
        <div className="footer-brand">
          <h2>TaskManager</h2>
          <p>Organize smarter, achieve more. Manage your tasks with simplicity and power.</p>
        </div>

        {/* Quick Links */}
        <div className="footer-section">
          <h3>Quick Links</h3>
          <ul>
            <li><a href="/">About Us</a></li>
            <li><a href="/">Careers</a></li>
            <li><a href="/">Help Center</a></li>
            <li><a href="/">Blog</a></li>
          </ul>
        </div>

        {/* Policies */}
        <div className="footer-section">
          <h3>Legal</h3>
          <ul>
            <li><a href="/">Terms of Service</a></li>
            <li><a href="/">Privacy Policy</a></li>
            <li><a href="/">Cookie Policy</a></li>
          </ul>
        </div>
      </div>

      {/* Bottom bar */}
      <div className="footer-bottom">
        <p>© {new Date().getFullYear()} TaskManager App. All rights reserved.</p>
      </div>
    </footer>
  );
};

export default Footer;
