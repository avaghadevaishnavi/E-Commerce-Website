package com.example.hello.service;



import java.util.List;

import com.example.hello.entity.Customer;


public interface CustomerService {

    Customer saveCustomer(Customer customer);

    Customer getCustomerById(int id);

    Customer updateCustomer(int id, Customer customer);

    void deleteCustomer(int id);

    List<Customer> getAllCustomers();

    Customer login(String email, String password);
}
