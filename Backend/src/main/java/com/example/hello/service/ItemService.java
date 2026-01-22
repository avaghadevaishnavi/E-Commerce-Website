package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Items;

public interface ItemService {
	
	Items saveItems(Items items);
	Items getItemById(int i_id);
	Items updateItem(int i_id, Items items);
	void deleteItem(int i_id);
	List<Items>getAllitems();

}
