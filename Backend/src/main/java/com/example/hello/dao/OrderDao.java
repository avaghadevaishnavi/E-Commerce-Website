package com.example.hello.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hello.entity.Order;
import com.example.hello.exception.CustomerNotFoundException;
import com.example.hello.exception.OrderNotFoundException;
import com.example.hello.repository.Orderrepository;
import com.example.hello.service.OderService;

@Service
public class OrderDao implements OderService {
	
	private Orderrepository repository;

	@Override
	public Order saveOrder(Order order) {
		return repository.save(order);
	}

	@Override
	public Order getOrderById(int o_id) {
		return repository.findById(o_id).orElseThrow(()->new OrderNotFoundException("customer not found"+o_id));
	}

//	@Override
//	public Order updateorder(int o_id, Order order) {
//		
//		Order existing=repository.findById(o_id).orElse(null);
//		if(existing!=null) {
//			existing.set
//		}
//		return null;
//	}

	@Override
	public void deleteOrder(int o_id) {
repository.deleteById(o_id);		
	}

	@Override
	public List<Order> getAllOrder() {
		return repository.findAll();
	}

}
