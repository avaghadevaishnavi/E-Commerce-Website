import { useState } from "react";
import axios from "axios";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import { useNavigate } from "react-router-dom";

export default function PlaceOrder() {
  const [pincode, setPincode] = useState("");
  const [street, setStreet] = useState("");
  const [apartment, setApartment] = useState("");
  const [paymentMode, setPaymentMode] = useState("Cash");
  const [loading, setLoading] = useState(false);
  const navigate=useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();

    const addressData = {
      pincode,
      street,
      apartment,
    };

    try {
      setLoading(true);

      await axios.post(
        "http://localhost:8080/api/address",
        addressData
      );

      toast.success(`Order placed successfully!  
Payment Mode: ${paymentMode}`, {
        position: "top-right",
        autoClose: 3000,
      });

      // Clear form after success
      setPincode("");
      setStreet("");
      setApartment("");
      setPaymentMode("Cash");

      setTimeout(() => {
      navigate("/");
    }, 2000);

    } catch (error) {
      console.error(error);
      toast.error("Failed to save address!", {
        position: "top-right",
        autoClose: 3000,
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <>
      <ToastContainer />

      <div className="min-h-screen flex items-center justify-center bg-[#F9F8F6] p-6">
        <form
          onSubmit={handleSubmit}
          className="w-full max-w-md rounded-3xl shadow-lg p-8"
          style={{ backgroundColor: "#EFE9E3" }}
        >
          <h2
            className="text-2xl font-extrabold mb-8 text-center"
            style={{ color: "#9E8C73" }}
          >
            Delivery Address
          </h2>

          {/* PINCODE */}
          <input
            type="text"
            value={pincode}
            placeholder="Pincode"
            onChange={(e) => setPincode(e.target.value)}
            className="w-full p-3 mb-4 rounded-xl border bg-white"
            required
          />

          {/* STREET */}
          <input
            type="text"
            value={street}
            placeholder="Street"
            onChange={(e) => setStreet(e.target.value)}
            className="w-full p-3 mb-4 rounded-xl border bg-white"
            required
          />

          {/* APARTMENT */}
          <input
            type="text"
            value={apartment}
            placeholder="Apartment / Flat No."
            onChange={(e) => setApartment(e.target.value)}
            className="w-full p-3 mb-6 rounded-xl border bg-white"
            required
          />

          {/* PAYMENT MODE */}
          <select
            value={paymentMode}
            onChange={(e) => setPaymentMode(e.target.value)}
            className="w-full p-3 mb-8 rounded-xl border bg-white"
          >
            <option value="Cash">Cash on Delivery</option>
            <option value="UPI">UPI</option>
            <option value="Card">Debit / Credit Card</option>
          </select>

          {/* BUTTON */}
          <button
            type="submit"
            disabled={loading}
            className="w-full py-3 rounded-2xl font-semibold text-white transition hover:opacity-90"
            style={{ backgroundColor: "#C9B59C" }}
          >
            {loading ? "Placing Order..." : "Place Order"}
          </button>

          <p className="text-xs text-gray-500 text-center mt-5">
            Your order will be delivered within 3–5 business days
          </p>
        </form>
      </div>
    </>
  );
}