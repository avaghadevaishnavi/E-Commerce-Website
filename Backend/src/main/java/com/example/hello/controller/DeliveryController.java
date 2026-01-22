package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Delivery;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.DeliveryService;



@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Delivery>> saveDelivery(@RequestBody Delivery delivery) {

        Delivery saved = deliveryService.saveDelivery(delivery);

        ResponseStructure<Delivery> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Delivery saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Delivery>> getDelivery(@PathVariable int id) {

        Delivery delivery = deliveryService.getDeliveryByid(id);

        ResponseStructure<Delivery> response = new ResponseStructure<>();

        if (delivery != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Delivery retrieved successfully");
            response.setData(delivery);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Delivery not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteDelivery(@PathVariable int id) {

        deliveryService.deleteDelivery(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Delivery deleted successfully");
        response.setData("Delivery deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Delivery>>> getAllDeliveries() {

        List<Delivery> deliveries = deliveryService.getAlldeliveries();

        ResponseStructure<List<Delivery>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All deliveries fetched successfully");
        response.setData(deliveries);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
