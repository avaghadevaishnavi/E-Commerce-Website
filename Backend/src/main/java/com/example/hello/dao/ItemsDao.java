package com.example.hello.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Items;
import com.example.hello.exception.ItemsNotFoundException;
import com.example.hello.exception.OrderItemNotFoundException;
import com.example.hello.repository.Itemrepository;
import com.example.hello.service.ItemService;

@Service
public class ItemsDao  implements ItemService{
	
	@Autowired
	private Itemrepository repository;

	@Override
	public Items saveItems(Items items) {
		// TODO Auto-generated method stub
		return repository.save(items);
	}

	@Override
	public Items getItemById(int i_id) {
		// TODO Auto-generated method stub
		return repository.findById(i_id).orElseThrow(()->new ItemsNotFoundException("Items not found"+i_id));
	}

	@Override
	public Items updateItem(int i_id, Items items) {
		
		Items existing=repository.findById(i_id).orElse(null);
		if(existing!=null) {
			existing.setI_name(items.getI_name());
			existing.setI_price(items.getI_price());
			existing.setI_quantity(items.getI_quantity());
			existing.setI_image(items.getI_image());
			
			return repository.save(existing);
		}
		return null;
	}

	@Override
	public void deleteItem(int i_id) {
repository.deleteById(i_id);		
	}

	@Override
	public List<Items> getAllitems() {
		return repository.findAll();
	}

}
