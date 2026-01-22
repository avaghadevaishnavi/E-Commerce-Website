package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Address;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.Addressservice;


@RestController
@RequestMapping("/api/address")
public class AddressController {

    @Autowired
    private Addressservice addressService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {

        Address saved = addressService.saveAdress(address);

        ResponseStructure<Address> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Address saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Address>> getAddress(@PathVariable int id) {

        Address address = addressService.getAddressbyid(id);

        ResponseStructure<Address> response = new ResponseStructure<>();

        if (address != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Address retrieved successfully");
            response.setData(address);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Address not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Address>> updateAddress(
            @PathVariable int id,
            @RequestBody Address address) {

        Address updated = addressService.updateAddress(id, address);

        ResponseStructure<Address> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Address updated successfully");
        response.setData(updated);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteAddress(@PathVariable int id) {

        addressService.deleteAdress(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Address deleted successfully");
        response.setData("Address deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Address>>> getAllAddress() {

        List<Address> addresses = addressService.getallAddresses();

        ResponseStructure<List<Address>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All addresses fetched successfully");
        response.setData(addresses);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}