package com.example.hello.service;



import java.util.List;

import com.example.hello.entity.Admin;


public interface AdminService {

    Admin saveAdmin(Admin admin);

    Admin getAdminById(int id);

    Admin updateAdmin(int id, Admin admin);

    void deleteAdmin(int id);

    List<Admin> getAllAdmins();

    Admin login(String email, String password);
}
