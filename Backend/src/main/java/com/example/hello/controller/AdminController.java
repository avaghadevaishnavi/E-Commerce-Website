package com.example.hello.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Admin;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.AdminService;



@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Admin>> saveAdmin(@RequestBody Admin admin) {

        Admin saved = adminService.saveAdmin(admin);

        ResponseStructure<Admin> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Admin saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Admin>> getAdmin(@PathVariable int id) {

        Admin admin = adminService.getAdminById(id);

        ResponseStructure<Admin> response = new ResponseStructure<>();

        if (admin != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Admin retrieved successfully");
            response.setData(admin);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Admin not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Admin>> updateAdmin(@PathVariable int id,@RequestBody Admin admin){
    	
    	Admin updated = adminService.updateAdmin(id, admin);
    	ResponseStructure<Admin> response = new ResponseStructure<>();
    	response.setStatuscode(HttpStatus.OK.value());
    	response.setMessage("Admin updated successfully");
    	response.setData(updated);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteAdmin(@PathVariable int id){
    	adminService.deleteAdmin(id);
    	
    	ResponseStructure<Admin> response = new ResponseStructure<>();
    	response.setStatuscode(HttpStatus.OK.value());
    	response.setMessage("Admin deleted successfully");
    	response.setData(null);
		return null;
    	
    
    	
    }
    
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Admin>>> getallAdmin() {
     List<Admin> allAdmins = adminService.getAllAdmins();
 	ResponseStructure<List<Admin>> response = new ResponseStructure<>();
 	response.setStatuscode(HttpStatus.OK.value());
	response.setMessage("get all admin");
	response.setData(allAdmins);
	return new ResponseEntity<>(response, HttpStatus.OK);

    }
    
    @GetMapping("/{email}/{password}")
    public ResponseEntity<ResponseStructure<Admin>>login(@PathVariable String email,@PathVariable String password){
    	Admin adminverification = adminService.login(email, password);
    	ResponseStructure<Admin> response = new ResponseStructure<>();
    	response.setStatuscode(HttpStatus.OK.value());
    	response.setMessage("Admim login sucessfully");
    	response.setData(adminverification);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }

    
    
    
}
