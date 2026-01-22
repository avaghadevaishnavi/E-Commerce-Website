package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Order;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.OderService;



@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
     private OderService orderService;

    // Save a new order
    @PostMapping
    public ResponseEntity<ResponseStructure<Order>> saveOrder(@RequestBody Order order) {
        Order saved = orderService.saveOrder(order);

        ResponseStructure<Order> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Order saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Order>> getOrder(@PathVariable int id) {
        Order order = orderService.getOrderById(id);

        ResponseStructure<Order> response = new ResponseStructure<>();

        if (order != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Order retrieved successfully");
            response.setData(order);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Order not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Delete order by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteOrder(@PathVariable int id) {
        orderService.deleteOrder(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Order deleted successfully");
        response.setData("Order deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all orders
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Order>>> getAllOrders() {
        List<Order> orders = orderService.getAllOrder();

        ResponseStructure<List<Order>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All orders fetched successfully");
        response.setData(orders);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
