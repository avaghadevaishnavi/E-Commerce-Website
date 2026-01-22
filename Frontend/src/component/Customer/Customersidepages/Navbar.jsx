import { NavLink, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import { FiMenu, FiX } from "react-icons/fi";
import { FaShoppingCart } from "react-icons/fa";

export default function Navbar() {
  const navigate = useNavigate();
  const [open, setOpen] = useState(false);
  const [customer, setCustomer] = useState(null);
  const [cartCount, setCartCount] = useState(0);

  // check login on load
  useEffect(() => {
    const storedCustomer = localStorage.getItem("customer");
    if (storedCustomer) {
      setCustomer(JSON.parse(storedCustomer));
    }
  }, []);

  // update cart count
  const updateCartCount = () => {
    const cart = JSON.parse(localStorage.getItem("cart")) || [];
    const total = cart.reduce((sum, item) => sum + item.quantity, 0);
    setCartCount(total);
  };

  useEffect(() => {
    updateCartCount();
    window.addEventListener("cartUpdated", updateCartCount);

    return () => {
      window.removeEventListener("cartUpdated", updateCartCount);
    };
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("customer");
    setCustomer(null);
    navigate("/");
  };

  return (
    <nav className="bg-white shadow-md sticky top-0 z-50">
      {/* MAIN BAR */}
      <div className="flex items-center justify-between px-6 md:px-10 py-4">
        {/* LOGO */}
        <h1
          className="text-3xl font-extrabold cursor-pointer"
           style={{ color: "#9E8C73" }}
          onClick={() => navigate("/")}
        >
          FashionStore
        </h1>

        {/* DESKTOP MENU */}
        <div className="hidden md:flex gap-8 text-lg font-medium">
          <NavLink to="/" className="hover:text-gray-400">
            Home
          </NavLink>
          <NavLink to="/men" className="hover:text-gray-400">
            Men
          </NavLink>
          <NavLink to="/women" className="hover:text-gray-400">
            Women
          </NavLink>
          <NavLink to="/kids" className="hover:text-gray-400">
            Kids
          </NavLink>
        </div>

        {/* RIGHT SIDE (CART + AUTH) */}
        <div className="hidden md:flex items-center gap-6">
          {/* CART ICON */}
          <div
            className="relative cursor-pointer"
            onClick={() => navigate("/productDetails")}
          >
            <FaShoppingCart size={22} />
            {cartCount > 0 && (
              <span className="absolute -top-2 -right-2 bg-red-600 text-white text-xs px-2 rounded-full">
                {cartCount}
              </span>
            )}
          </div>

          {/* AUTH BUTTON */}
          {!customer ? (
            <button
              onClick={() => navigate("/customerlogin")}
              className="px-6 py-2 bg-black text-white rounded-lg hover:bg-gray-700 transition"
            >
              Login
            </button>
          ) : (
            <button
              onClick={handleLogout}
              className="px-6 py-2 bg-gray-800 text-white rounded-lg hover:bg-gray-700 transition"
            >
              Logout
            </button>
          )}
        </div>

        {/* MOBILE MENU ICON */}
        <button
          className="md:hidden text-3xl text-black"
          onClick={() => setOpen(!open)}
        >
          {open ? <FiX /> : <FiMenu />}
        </button>
      </div>

      {/* MOBILE MENU */}
      {open && (
        <div className="md:hidden flex flex-col gap-6 px-6 py-6 bg-white shadow-lg text-lg font-medium">
          <NavLink onClick={() => setOpen(false)} to="/">
            Home
          </NavLink>
          <NavLink onClick={() => setOpen(false)} to="/men">
            Men
          </NavLink>
          <NavLink onClick={() => setOpen(false)} to="/women">
            Women
          </NavLink>
          <NavLink onClick={() => setOpen(false)} to="/kids">
            Kids
          </NavLink>

          {/* MOBILE CART */}
          <div
            className="flex items-center gap-3 cursor-pointer"
            onClick={() => {
              setOpen(false);
              navigate("/productDetails");
            }}
          >
            <FaShoppingCart />
            <span>Cart ({cartCount})</span>
          </div>

          {!customer ? (
            <button
              onClick={() => {
                setOpen(false);
                navigate("/customerlogin");
              }}
              className="mt-4 px-6 py-2 bg-black text-white rounded-lg hover:bg-gray-700 transition"
            >
              Login
            </button>
          ) : (
            <button
              onClick={() => {
                setOpen(false);
                handleLogout();
              }}
              className="mt-4 px-6 py-2 bg-gray-800 text-white rounded-lg hover:bg-gray-700 transition"
            >
              Logout
            </button>
          )}
        </div>
      )}
    </nav>
  );
}
