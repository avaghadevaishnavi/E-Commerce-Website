import axios from "axios";

const API_URL = "http://localhost:8080/api/order-items";

export const saveOrderItem = (orderItem) => {
  return axios.post(API_URL, orderItem);
};

export const deleteOrderItem = (orderItemId) => {
  return axios.delete(`${API_URL}/${orderItemId}`); 
};