import { useEffect, useState } from "react";
import { toast, ToastContainer } from "react-toastify";
import { useNavigate } from "react-router-dom";
import { deleteOrderItem } from "../../../services/orderItemService";


export default function ProductDetails() {
  const [cartItems, setCartItems] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    const cart = JSON.parse(localStorage.getItem("cart")) || [];
    setCartItems(cart);
  }, []);

  const handleCheckout = () => {
    const customer = localStorage.getItem("customer");

    if (!customer) {
      toast.warning("Please login first to place order");
      return;
    }

    navigate("/place-order");
  };

  // 💰 Total price
  const totalPrice = cartItems.reduce(
    (total, item) => total + item.i_price * item.quantity,
    0
  );

  // ❌ REMOVE ITEM (UI + DB if exists)
  const removeFromCart = async (item) => {
    // 1️⃣ Always remove from UI
    const updatedCart = cartItems.filter(
      (cartItem) => cartItem.i_id !== item.i_id
    );

    setCartItems(updatedCart);
    localStorage.setItem("cart", JSON.stringify(updatedCart));

    // 2️⃣ Delete from DB ONLY if orderitem_id exists
    if (item.orderitem_id) {
      try {
        await deleteOrderItem(item.orderitem_id);
        toast.success("Item removed from cart");
      } catch (err) {
        console.error(err);
        toast.error("Failed to remove item from database");
      }
    } else {
      toast.success("Item removed from cart");
    }

    window.dispatchEvent(new Event("cartUpdated"));
  };

  return (
    <>
      <ToastContainer />

      <div className="p-8 bg-[#F9F8F6] min-h-screen">
        <h2 className="text-3xl font-bold mb-6 text-center">Cart Items</h2>

        {cartItems.length === 0 ? (
          <p className="text-center text-gray-500">Your cart is empty</p>
        ) : (
          <>
            <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-8">
              {cartItems.map((item) => (
                <div
                  key={item.orderitem_id || item.i_id}
                  className="bg-white rounded-2xl shadow-md hover:shadow-xl transition p-4 relative"
                >
                  <img
                    src={item.i_img}
                    alt={item.i_name}
                    className="h-44 w-full object-cover rounded-xl"
                  />

                  <h3 className="mt-3 font-semibold text-lg">
                    {item.i_name}
                  </h3>

                  <p className="text-xl font-bold mt-1">
                    ₹{item.i_price}
                  </p>

                  <p className="text-sm text-gray-500 mt-1">
                    Quantity: {item.quantity}
                  </p>

                  <p className="font-semibold mt-2">
                    Item Total: ₹{item.i_price * item.quantity}
                  </p>

                  <button
                    onClick={() => removeFromCart(item)}
                    className="absolute bottom-4 right-4 bg-red-500 hover:bg-red-600 text-white py-2 px-4 rounded-xl transition"
                  >
                    Remove
                  </button>
                </div>
              ))}
            </div>

            {/* TOTAL */}
            <div className="mt-12 bg-white p-8 rounded-2xl shadow-md max-w-lg mx-auto border">
              <div className="flex justify-between items-center mb-4">
                <h3 className="text-lg font-semibold text-gray-600">
                  Total Amount
                </h3>
                <p className="text-3xl font-extrabold text-gray-900">
                  ₹{totalPrice}
                </p>
              </div>

              <div className="border-t my-6"></div>

              <button
                onClick={handleCheckout}
                className="w-full bg-black hover:bg-gray-800 text-white py-3 rounded-xl transition"
              >
                Proceed to Checkout
              </button>

              <p className="text-xs text-gray-500 mt-4 text-center">
                Taxes and delivery charges calculated at checkout
              </p>
            </div>
          </>
        )}
      </div>
    </>
  );
}