package com.example.hello.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hello.entity.Payment;
import com.example.hello.exception.OrderItemNotFoundException;
import com.example.hello.exception.PaymentNotFoundException;
import com.example.hello.repository.Paymentrepository;
import com.example.hello.service.PaymentService;
@Service
public class PaymentDao implements PaymentService {

	@Autowired
	private Paymentrepository repository;
	
	@Override
	public Payment savepayment(Payment payment) {
		// TODO Auto-generated method stub
		return  repository.save(payment);
	}

	@Override
	public Payment getpaymentById(int p_id) {
		// TODO Auto-generated method stub
		return repository.findById(p_id).orElseThrow(()->new PaymentNotFoundException("customer not found"+p_id));
	}

	

	@Override
	public void deletePayment(int p_id) {
      repository.deleteById(p_id);		
	}

	@Override
	public List<Payment> getallpayment() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

}
