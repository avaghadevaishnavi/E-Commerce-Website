import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
// import './App.css'
import Login from './component/Login'

import { BrowserRouter, Route, Routes } from 'react-router-dom'
import CustomerLoginpage from './component/Customer/CustomerLogin/CustomerLoginpage'
import Home from './component/Home'
import Men from './component/Customer/Customersidepages/Men'
import Women from './component/Customer/Customersidepages/Women'
import Kids from './component/Customer/Customersidepages/Kids'
import ProductDetails from './component/Customer/Customersidepages/ProductDetails'
import PlaceOrder from './component/Customer/Customersidepages/PlaceOrder'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
   <BrowserRouter>
   <Routes>
    <Route  path='/' element={<Home/>}/>
    <Route path='/admin' element={<Login/>}/>
    <Route path='/customerlogin' element={<CustomerLoginpage/>}/>
     <Route path="/men" element={<Men />} />
        <Route path="/women" element={<Women />} />
        <Route path="/kids" element={<Kids />} />
                <Route path="/productDetails" element={<ProductDetails />} />
          <Route path="/place-order" element={<PlaceOrder />} />
   </Routes>
   </BrowserRouter>
    </>
  )
}

export default App
