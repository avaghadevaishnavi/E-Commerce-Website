package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Order;

public interface OderService {

	Order saveOrder(Order order);
	Order getOrderById(int o_id);
//	Order updateorder(int o_id, Order order);
	void deleteOrder(int o_id);
	List<Order>getAllOrder();
	
	
}
