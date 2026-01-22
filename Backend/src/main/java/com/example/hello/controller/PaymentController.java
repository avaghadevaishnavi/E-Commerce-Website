package com.example.hello.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Payment;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.PaymentService;



@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Save a new payment
    @PostMapping
    public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment) {

        Payment saved = paymentService.savepayment(payment);

        ResponseStructure<Payment> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Payment saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Payment>> getPayment(@PathVariable int id) {

        Payment payment = paymentService.getpaymentById(id);

        ResponseStructure<Payment> response = new ResponseStructure<>();

        if (payment != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Payment retrieved successfully");
            response.setData(payment);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Payment not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Delete payment by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deletePayment(@PathVariable int id) {

        paymentService.deletePayment(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Payment deleted successfully");
        response.setData("Payment deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all payments
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {

        List<Payment> payments = paymentService.getallpayment();

        ResponseStructure<List<Payment>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All payments fetched successfully");
        response.setData(payments);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
