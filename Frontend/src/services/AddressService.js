import axios from "axios";

const BASE_URL = "http://localhost:8080/api/address";

export const saveAddress = (address) => {
  return axios.post(BASE_URL, address);
};