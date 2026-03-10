import axios from'axios'


//get the API_URL
const API_URL = "http://localhost:8081/catalog-service/v1/products"
//const API_URL ="http://localhost:9000/catalog/v1/products"
// not a component

// let name='Priya';
// console.log('welcome ',name);
// console.log(`welcome ${name}`);

export const getAllProducts = ()=>{
   return axios.get(API_URL);
}

export const getProductById = (id)=>{
   return axios.get(`${API_URL}/productId/${id}`)
}

