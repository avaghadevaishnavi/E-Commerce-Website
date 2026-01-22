package com.example.hello.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Orderitem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderitem_id;
	private  int o_quantity;
	private double o_price;
	
	
	@ManyToOne
	@JoinColumn(name="order_id")
	@JsonIgnore
	private Order order;


	public int getOrderitem_id() {
		return orderitem_id;
	}


	public void setOrderitem_id(int orderitem_id) {
		this.orderitem_id = orderitem_id;
	}


	public int getO_quantity() {
		return o_quantity;
	}


	public void setO_quantity(int o_quantity) {
		this.o_quantity = o_quantity;
	}


	public double getO_price() {
		return o_price;
	}


	public void setO_price(double o_price) {
		this.o_price = o_price;
	}


	public Order getOrder() {
		return order;
	}


	public void setOrder(Order order) {
		this.order = order;
	}
	
	
}
