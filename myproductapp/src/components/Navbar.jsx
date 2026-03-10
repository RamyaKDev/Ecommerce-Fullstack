import { NavLink } from 'react-router-dom'
import './Navbar.css'

const Navbar = () => {
  return (
    <nav>
      <NavLink to="/" className="navlink">Home</NavLink>
      <NavLink to="products"  className="navlink">Products</NavLink>
    </nav>
  )
}

export default Navbar
