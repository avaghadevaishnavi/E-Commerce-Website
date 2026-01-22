package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Delivery;

public interface Deliveryrepository extends JpaRepository<Delivery, Integer> {

}
