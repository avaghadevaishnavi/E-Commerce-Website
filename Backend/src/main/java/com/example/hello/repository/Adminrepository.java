package com.example.hello.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.entity.Admin;


public interface Adminrepository extends JpaRepository<Admin, Integer> {

    Admin findByEmailAndPassword(String email, String password);
}