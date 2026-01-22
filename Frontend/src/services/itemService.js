import axios from "axios";

const itemService = axios.create({
  baseURL: "http://localhost:8080/api/items",
  headers: {
    "Content-Type": "application/json",
  },
});

export const getAllItems = () => itemService.get("/all");

export default itemService;