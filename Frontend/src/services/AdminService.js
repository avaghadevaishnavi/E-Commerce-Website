import axios from "axios";

const BASE_URL = "http://localhost:8080/api/admin";

export const loginAdmin = (admin) => {
  return axios.post(`${BASE_URL}/login`, admin);
};
