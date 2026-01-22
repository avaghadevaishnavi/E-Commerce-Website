package com.example.hello.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Customer;


public interface Customerrepository extends JpaRepository<Customer, Integer> {

    Customer findByEmailAndPassword(String email, String password);
}
