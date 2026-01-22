package com.example.hello.dao;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Admin;
import com.example.hello.exception.CustomerNotFoundException;
import com.example.hello.repository.Adminrepository;
import com.example.hello.repository.Customerrepository;
import com.example.hello.service.AdminService;


@Service
public class AdminDAo implements  AdminService {

    private final Customerrepository customerrepository;

    @Autowired
    private Adminrepository repository;

    AdminDAo(Customerrepository customerrepository) {
        this.customerrepository = customerrepository;
    }

    @Override
    public Admin saveAdmin(Admin admin) {
        return repository.save(admin);
    }

    @Override
    public Admin getAdminById(int id) {
        return repository.findById(id).orElseThrow(()->
        new CustomerNotFoundException("customer not found with id"+id));
    }

    @Override
    public Admin updateAdmin(int id, Admin admin) {
        Admin existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(admin.getName());
            existing.setEmail(admin.getEmail());
            existing.setPassword(admin.getPassword());
            existing.setConfirmPassword(admin.getConfirmPassword());
            existing.setRole(admin.getRole());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteAdmin(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return repository.findAll();
    }

    @Override
    public Admin login(String email, String password) {
        return repository.findByEmailAndPassword(email, password);
    }
}