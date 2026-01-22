package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Items;

public interface Itemrepository extends JpaRepository<Items, Integer> {

}
