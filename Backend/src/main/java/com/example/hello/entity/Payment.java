package com.example.hello.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int p_id;
	@Enumerated(EnumType.STRING)
	private PaymentMode mode;
	

	@OneToOne
	@JoinColumn(name="delivery_id")
	@JsonIgnore
private Delivery delivery;


	public int getP_id() {
		return p_id;
	}


	public void setP_id(int p_id) {
		this.p_id = p_id;
	}


	public PaymentMode getMode() {
		return mode;
	}


	public void setMode(PaymentMode mode) {
		this.mode = mode;
	}


	public Delivery getDelivery() {
		return delivery;
	}


	public void setDelivery(Delivery delivery) {
		this.delivery = delivery;
	}
	
}
