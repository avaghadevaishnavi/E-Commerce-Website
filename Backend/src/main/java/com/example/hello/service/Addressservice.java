package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Address;

public interface Addressservice {

	Address saveAdress(Address address);
	Address getAddressbyid(int add_id);
	Address updateAddress (int add_id, Address address);
	void deleteAdress(int add_id);
	List<Address>getallAddresses();
}
