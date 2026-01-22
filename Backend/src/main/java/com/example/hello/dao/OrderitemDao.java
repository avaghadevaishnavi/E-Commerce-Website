package com.example.hello.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Orderitem;
import com.example.hello.exception.CustomerNotFoundException;
import com.example.hello.exception.OrderItemNotFoundException;
import com.example.hello.repository.Orderitemrepository;
import com.example.hello.repository.Orderrepository;
import com.example.hello.service.OrderItemService;

@Service
public class OrderitemDao  implements OrderItemService{
	
	@Autowired
	private Orderitemrepository repository;

	@Override
	public Orderitem saveorderitem(Orderitem orderitem) {
		return repository.save(orderitem);
	}

	@Override
	public Orderitem getorderitemById(int orderitem_id) {
		// TODO Auto-generated method stub
		return repository.findById(orderitem_id).orElseThrow(()->new OrderItemNotFoundException("customer not found"+orderitem_id));
	}

	@Override
	public Orderitem updateorderitem(int orderitem_id, Orderitem orderitem) {
		
	Orderitem existing =repository.findById(orderitem_id).orElse(null);
	if(existing!=null) {
		existing.setO_quantity(orderitem.getO_quantity());
		existing.setO_price(orderitem.getO_price());
		return repository.save(existing);
	}
		return null;
	}

	@Override
	public void deleteorderitem(int orderitem_id) {
repository.deleteById(orderitem_id);		
	}

	@Override
	public List<Orderitem> getAllorderitem() {
		return repository.findAll();
	}

}
