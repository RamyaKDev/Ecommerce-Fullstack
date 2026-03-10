import { Route, Routes } from "react-router-dom";
import "./App.css";
import Products from "./pages/Products";
import ProductsList from "./pages/ProductsList";
import ProductDetails from "./pages/ProductDetails";
import PageNotFound from "./pages/PageNotFound";
import Navbar from "./components/Navbar";
import Home from "./pages/Home";

function App() {

  return (
    <>
      <Navbar />
      <Routes>
        <Route path="/" index element={<Home />}></Route>
        <Route path="products" element={<Products />}>
          <Route index element={<ProductsList />}></Route>
          <Route path=":id" element={<ProductDetails />}></Route>
        </Route>
        <Route path="*" index element={<PageNotFound />}></Route>
       
      </Routes>
    </>
  );
}

export default App;
