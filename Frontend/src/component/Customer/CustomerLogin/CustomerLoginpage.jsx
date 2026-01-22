import React, { useState, useEffect } from "react";
import customerAxios from "../../../services/customerAxios";
import { toast, ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import { useNavigate } from "react-router-dom";

export default function CustomerLoginpage() {
  const [isSignup, setIsSignup] = useState(false);
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    name: "",
    phoneNo: "",
    email: "",
    password: "",
    confirmPassword: ""
  });

  // 🔹 AUTO LOGIN CHECK
  useEffect(() => {
    const customer = localStorage.getItem("customer");
    if (customer) {
      navigate("/");
    }
  }, [navigate]);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      if (isSignup) {
        if (formData.password !== formData.confirmPassword) {
          toast.error("Passwords do not match");
          return;
        }

        await customerAxios.post("", formData);
        toast.success("Signup successful! Please login");
        setIsSignup(false);
      } else {
        const res = await customerAxios.post("/login", {
          email: formData.email,
          password: formData.password
        });

        toast.success("Login successful");

        // 🔹 SAVE LOGIN DATA (PERSISTENT)
        localStorage.setItem("customer", JSON.stringify(res.data.data));

        navigate("/");
      }
    } catch (err) {
      toast.error("Invalid email or password");
    }
  };

  return (
    <>
      <ToastContainer position="top-right" autoClose={2000} />

      <div className="min-h-screen flex items-center justify-center bg-[#F9F8F6] px-4">
        <div
          className="w-full max-w-md rounded-3xl shadow-lg p-8"
          style={{ backgroundColor: "#EFE9E3" }}
        >
          <h2
            className="text-3xl font-extrabold text-center mb-8"
            style={{ color: "#9E8C73" }}
          >
            {isSignup ? "Create Account" : "Customer Login"}
          </h2>

          <form className="space-y-4" onSubmit={handleSubmit}>
            {isSignup && (
              <input
                type="text"
                name="name"
                placeholder="Full Name"
                onChange={handleChange}
                className="w-full px-4 py-3 rounded-xl border bg-white"
                required
              />
            )}

            {isSignup && (
              <input
                type="tel"
                name="phoneNo"
                placeholder="Phone Number"
                maxLength="10"
                onChange={handleChange}
                className="w-full px-4 py-3 rounded-xl border bg-white"
                required
              />
            )}

            <input
              type="email"
              name="email"
              placeholder="Email"
              onChange={handleChange}
              className="w-full px-4 py-3 rounded-xl border bg-white"
              required
            />

            <input
              type="password"
              name="password"
              placeholder="Password"
              onChange={handleChange}
              className="w-full px-4 py-3 rounded-xl border bg-white"
              required
            />

            {isSignup && (
              <input
                type="password"
                name="confirmPassword"
                placeholder="Confirm Password"
                onChange={handleChange}
                className="w-full px-4 py-3 rounded-xl border bg-white"
                required
              />
            )}

            <button
              type="submit"
              className="w-full py-3 rounded-2xl font-semibold text-white"
              style={{ backgroundColor: "#C9B59C" }}
            >
              {isSignup ? "Sign Up" : "Login"}
            </button>
          </form>

          <p className="text-center text-gray-600 mt-6">
            {isSignup ? (
              <>
                Already have an account?{" "}
                <span
                  onClick={() => setIsSignup(false)}
                  className="font-semibold cursor-pointer"
                  style={{ color: "#9E8C73" }}
                >
                  Login
                </span>
              </>
            ) : (
              <>
                Don’t have an account?{" "}
                <span
                  onClick={() => setIsSignup(true)}
                  className="font-semibold cursor-pointer"
                  style={{ color: "#9E8C73" }}
                >
                  Sign up
                </span>
              </>
            )}
          </p>
        </div>
      </div>
    </>
  );
}
