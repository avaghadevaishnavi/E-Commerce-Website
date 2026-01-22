package com.example.hello.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Delivery {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int d_id;


@ManyToOne
@JoinColumn(name="customer_id")
@JsonBackReference
private Customer customer;

@OneToMany(mappedBy = "delivery",cascade = CascadeType.ALL)
@JsonIgnore
private List<Order>orders;

public int getD_id() {
	return d_id;
}

public void setD_id(int d_id) {
	this.d_id = d_id;
}

public Customer getCustomer() {
	return customer;
}

public void setCustomer(Customer customer) {
	this.customer = customer;
}

public List<Order> getOrders() {
	return orders;
}

public void setOrders(List<Order> orders) {
	this.orders = orders;
}

public Payment getPayment() {
	return payment;
}

public void setPayment(Payment payment) {
	this.payment = payment;
}

public Address getAddress() {
	return address;
}

public void setAddress(Address address) {
	this.address = address;
}

@OneToOne(mappedBy = "delivery",cascade = CascadeType.ALL)
private Payment payment;

@OneToOne(cascade = CascadeType.ALL)
private Address address;

}
