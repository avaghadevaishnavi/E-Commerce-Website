import React, { useState } from "react";
import { loginAdmin } from "../services/AdminService";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

const Login = () => {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = (e) => {
    e.preventDefault();

    const admin = {
      email: email,
      password: password
    };

    loginAdmin(admin)
      .then((res) => {
        console.log(res.data);

      
        toast.success("Login successful ", {
          position: "top-right",
          autoClose: 3000,
        });

        localStorage.setItem("admin", JSON.stringify(res.data.data));
      })
      .catch((err) => {
        console.error(err);

        
        toast.error("Invalid email or password ", {
          position: "top-right",
          autoClose: 3000,
        });
      });
  };

  return (
    <div className="min-h-screen flex items-center justify-center">

      {/* Toast Container */}
      <ToastContainer />

      <div className="bg-white/90 backdrop-blur-md shadow-2xl rounded-2xl p-8 w-[350px]">
        <h2 className="text-2xl font-bold text-center mb-6 
               bg-gradient-to-r from-indigo-400 to-purple-700
               bg-clip-text text-transparent">
  Admin Login
</h2>

        <form onSubmit={handleLogin} className="space-y-5">
          <input
            type="email"
            placeholder="Enter email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
            className="w-full px-4 py-2 border border-gray-300 rounded-lg
              focus:outline-none focus:ring-2 focus:ring-purple-500"
          />

          <input
            type="password"
            placeholder="Enter password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
            className="w-full px-4 py-2 border border-gray-300 rounded-lg
              focus:outline-none focus:ring-2 focus:ring-purple-500"
          />

          <button
            type="submit"
            className="w-full bg-gradient-to-r from-indigo-400 to-purple-700
              hover:from-indigo-700 text-white py-2 rounded-lg
              hover:bg-purple-700 transition duration-300 font-semibold"
          >
            Login
          </button>
        </form>
      </div>
    </div>
  );
};

export default Login;
