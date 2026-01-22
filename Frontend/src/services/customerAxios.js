import axios from "axios";

const customerAxios = axios.create({
  baseURL: "http://localhost:8080/api/customer",
  headers: {
    "Content-Type": "application/json"
  }
});

export default customerAxios;
