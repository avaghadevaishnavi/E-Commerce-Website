package com.example.hello.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Customer;
import com.example.hello.exception.CustomerNotFoundException;
import com.example.hello.repository.Customerrepository;
import com.example.hello.service.CustomerService;



@Service
public class CustomerDao implements CustomerService {

    @Autowired
    private Customerrepository repository;

    @Override
    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public Customer getCustomerById(int id) {
        return repository.findById(id).orElseThrow(()->new CustomerNotFoundException("customer not found"+id));
    }

    @Override
    public Customer updateCustomer(int id, Customer customer) {
        Customer existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(customer.getName());
            existing.setPhoneNo(customer.getPhoneNo());
            existing.setEmail(customer.getEmail());
            existing.setPassword(customer.getPassword());
            existing.setConfirmPassword(customer.getConfirmPassword());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteCustomer(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    @Override
    public Customer login(String email, String password) {
        Customer customer = repository.findByEmailAndPassword(email, password);
        return customer; // repository already validates email+password
    }
}