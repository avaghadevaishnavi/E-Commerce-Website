package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Order;

public interface Orderrepository extends JpaRepository<Order, Integer> {

}
