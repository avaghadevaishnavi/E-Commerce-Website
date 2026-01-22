package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Orderitem;

public interface OrderItemService {

	
	Orderitem saveorderitem(Orderitem orderitem);
	Orderitem getorderitemById(int orderitem_id);
	Orderitem updateorderitem(int orderitem_id, Orderitem orderitem);
	void deleteorderitem(int orderitem_id);
	List<Orderitem>getAllorderitem();
}
