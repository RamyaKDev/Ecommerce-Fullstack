import { useEffect, useState } from "react"
import { getAllProducts } from "../service/ProductService";
import ProductCard from "../components/ProductCard";

const ProductsList = () => {
  const[products,setProducts]=useState([]);
  useEffect(() => {
  getAllProducts()
    .then((response) => {
      setProducts(response.data);
    })
    .catch((error) => {
      console.log(error);
    });
}, []);
  // useEffect(()=>{
  //   //this returns a promise
  //   getAllProducts()
  //   .then(response=>{
  //    setProducts(response.data); 
  //   //  console.log(response.data);
  //   },(error=>{
  //      console.log(error);
  //      throw error;
  //   }))
  //   .catch(e=>console.log(e))
  // },[])
  return (
   <>    
    <div>List of Products</div>
     <ul>
      {products.map(product=>
        <ProductCard key={product.productId} product={product}/>
      )}
     </ul>
    
    </>
  )
}

export default ProductsList