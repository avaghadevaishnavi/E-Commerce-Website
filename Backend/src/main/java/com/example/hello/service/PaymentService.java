package com.example.hello.service;

import java.util.List;

import com.example.hello.entity.Payment;

public interface PaymentService {

	
	Payment savepayment(Payment payment);
	Payment getpaymentById(int p_id);
//	Payment updatePayment(int p_id , Payment payment);
	void deletePayment(int p_id);
	List<Payment>getallpayment();
}
