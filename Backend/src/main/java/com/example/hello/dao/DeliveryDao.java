package com.example.hello.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hello.entity.Delivery;
import com.example.hello.exception.DeliveryNotFoundException;
import com.example.hello.repository.Deliveryrepository;
import com.example.hello.service.DeliveryService;
@Service
public class DeliveryDao  implements DeliveryService{
	
	private Deliveryrepository repository;

	@Override
	public Delivery saveDelivery(Delivery delivery) {
	
		return repository.save(delivery);
	}

	@Override
	public Delivery getDeliveryByid(int d_id) {
		// TODO Auto-generated method stub
		return repository.findById(d_id).orElseThrow(()->new DeliveryNotFoundException("delivery not found"+d_id));
	}

//	@Override
//	public Delivery updateDelivery(int d_id, Delivery delivery) {
//		
//		Delivery existing=repository.findById(d_id).orElse(null);
//		if(existing!=null) {
//			existing.set
//		}
//		return null;
//	}

	@Override
	public void deleteDelivery(int d_id) {
		repository.deleteById(d_id);
		
	}

	@Override
	public List<Delivery> getAlldeliveries() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

}
