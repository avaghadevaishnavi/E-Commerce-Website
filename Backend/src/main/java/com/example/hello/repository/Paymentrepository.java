package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Payment;

public interface Paymentrepository  extends JpaRepository<Payment, Integer>{

}
