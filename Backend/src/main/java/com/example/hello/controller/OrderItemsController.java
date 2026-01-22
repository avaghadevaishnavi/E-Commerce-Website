package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Orderitem;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.OrderItemService;



@RestController
@RequestMapping("/api/order-items")
public class OrderItemsController {

    @Autowired
    private OrderItemService orderItemsService;

    // Save a new order item
    @PostMapping
    public ResponseEntity<ResponseStructure<Orderitem>> saveOrderItem(@RequestBody Orderitem orderItems) {

    	Orderitem saved = orderItemsService.saveorderitem(orderItems);

        ResponseStructure<Orderitem> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Order item saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get order item by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Orderitem>> getOrderItem(@PathVariable int id) {

    	Orderitem orderItem = orderItemsService.getorderitemById(id);

        ResponseStructure<Orderitem> response = new ResponseStructure<>();

        if (orderItem != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Order item retrieved successfully");
            response.setData(orderItem);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Order item not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Update order item by ID
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Orderitem>> updateOrderItem(
            @PathVariable int id,
            @RequestBody Orderitem orderItems) {

    	Orderitem updated = orderItemsService.updateorderitem(id, orderItems);

        ResponseStructure<Orderitem> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Order item updated successfully");
        response.setData(updated);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Delete order item by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteOrderItem(@PathVariable int id) {

        orderItemsService.deleteorderitem(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Order item deleted successfully");
        response.setData("Order item deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all order items
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Orderitem>>> getAllOrderItems() {

        List<Orderitem> orderItems = orderItemsService.getAllorderitem();

        ResponseStructure<List<Orderitem>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All order items fetched successfully");
        response.setData(orderItems);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
