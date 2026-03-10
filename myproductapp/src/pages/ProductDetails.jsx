import React, { useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { getProductById } from '../service/ProductService';

const ProductDetails = () => {
  const navigate = useNavigate();
  const[product,setProduct] =useState({});
  const {id} =useParams();
  //call the method of the service
  useEffect(()=>{
    //returns a promise
   getProductById(id)
     .then(response=>{
        console.log(response.data);
        setProduct(response.data);
    },e=>console.log(e))
    
  },[id])
 

  return (
    <>
    <div>ProductDetails</div>
     <p>Name: {product.productName}</p>
      <p>Price: {product.price}</p>
      <p>Color:{product.features?.color}</p>
      <p>Brand:{product.brand?.brandName}</p>
      <p>Categories:
        {product.categories?.map(cat=>
          <li key={cat.categoryId}>{cat.categoryName}</li>
         )}
      </p>
  <p>DeliveryTypes:
        {product.deliveryTypes?.map(delivery=>
          <li key={delivery}>{delivery}</li>
         )}
  </p>
   <div>
     <button onClick={()=>navigate(-1)}>Back</button>
     <button >Add to Cart</button>
     </div>
      </>
  )
}

export default ProductDetails