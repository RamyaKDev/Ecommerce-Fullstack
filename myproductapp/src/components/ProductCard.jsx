
import { Link } from 'react-router-dom';
import './ProductCard.css'
const ProductCard = ({ product }) => {
  return (
    <>
      <div className="card">
        <h4>{product.productName}</h4>
        <h4>{product.price}</h4>
        <Link to={`${product.productId}`}>View Details</Link>
      </div>
    </>
  );
};

export default ProductCard;
