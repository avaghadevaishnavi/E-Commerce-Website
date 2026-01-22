package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Customer;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.CustomerService;


@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // SAVE CUSTOMER (SIGN UP)
    @PostMapping
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {

        Customer saved = customerService.saveCustomer(customer);

        ResponseStructure<Customer> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Customer saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET CUSTOMER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> getCustomer(@PathVariable int id) {

        Customer customer = customerService.getCustomerById(id);

        ResponseStructure<Customer> response = new ResponseStructure<>();

        if (customer != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Customer retrieved successfully");
            response.setData(customer);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Customer not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // UPDATE CUSTOMER
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(
            @PathVariable int id,
            @RequestBody Customer customer) {

        Customer updated = customerService.updateCustomer(id, customer);

        ResponseStructure<Customer> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Customer updated successfully");
        response.setData(updated);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // DELETE CUSTOMER
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteCustomer(@PathVariable int id) {

        customerService.deleteCustomer(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Customer deleted successfully");
        response.setData("Customer deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // GET ALL CUSTOMERS
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers() {

        List<Customer> customers = customerService.getAllCustomers();

        ResponseStructure<List<Customer>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All Customer data fetched successfully");
        response.setData(customers);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // CUSTOMER LOGIN
    @GetMapping("/{email}/{password}")
    public ResponseEntity<ResponseStructure<Customer>> login(
            @PathVariable String email,
            @PathVariable String password) {

        Customer customer = customerService.login(email, password);

        ResponseStructure<Customer> response = new ResponseStructure<>();

        if (customer != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Customer login successful");
            response.setData(customer);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.UNAUTHORIZED.value());
            response.setMessage("Invalid email or password");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}
