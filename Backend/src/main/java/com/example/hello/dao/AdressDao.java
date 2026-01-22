package com.example.hello.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Address;
import com.example.hello.exception.AddressNotFoundException;
import com.example.hello.repository.Addressrepository;
import com.example.hello.service.Addressservice;
@Service
public class AdressDao implements Addressservice {
	
	@Autowired
	private Addressrepository repository;

	@Override
	public Address saveAdress(Address address) {
		return repository.save(address);
	}

	@Override
	public Address getAddressbyid(int add_id) {
		return repository.findById(add_id).orElseThrow(()->new AddressNotFoundException("address not fount with id" +add_id));
	}

	@Override
	public Address updateAddress(int add_id, Address address) {
		Address existing=repository.findById(add_id).orElse(null);
		if(existing!=null) {
			existing.setApartment(address.getApartment());
			existing.setPincode(address.getPincode());
			existing.setStreet(address.getStreet());
			return repository.save(existing);
		}
		return null;
	}

	@Override
	public void deleteAdress(int add_id) {
     repository.deleteById(add_id);		
	}

	@Override
	public List<Address> getallAddresses() {
		return repository.findAll();
	}

}
