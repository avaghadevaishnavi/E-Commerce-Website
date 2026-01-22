package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Delivery;

public interface DeliveryService {

	
	Delivery saveDelivery(Delivery delivery);
	Delivery getDeliveryByid(int d_id);
//	Delivery updateDelivery(int d_id,Delivery delivery);
	void deleteDelivery(int d_id);
	List<Delivery>getAlldeliveries();
	
}
