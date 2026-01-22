package com.example.hello.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue (strategy =GenerationType.IDENTITY)
	private int o_id;
	@Enumerated (EnumType.STRING)
	private Orderstatus orderstatus;
	
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;
	
	
	@ManyToOne
	@JoinColumn(name="deliver_id")
	private Delivery delivery;
	

	
	public int getO_id() {
		return o_id;
	}


	public void setO_id(int o_id) {
		this.o_id = o_id;
	}


	public Orderstatus getOrderstatus() {
		return orderstatus;
	}


	public void setOrderstatus(Orderstatus orderstatus) {
		this.orderstatus = orderstatus;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}


	public Delivery getDelivery() {
		return delivery;
	}


	public void setDelivery(Delivery delivery) {
		this.delivery = delivery;
	}


	public Section getSection() {
		return section;
	}


	public void setSection(Section section) {
		this.section = section;
	}


	public List<Orderitem> getOrderitem() {
		return orderitem;
	}


	public void setOrderitem(List<Orderitem> orderitem) {
		this.orderitem = orderitem;
	}


	@ManyToOne
	@JoinColumn(name="section_id")
	private Section section;
	
	
	@OneToMany(cascade = CascadeType.ALL ,mappedBy = "order")
	private List<Orderitem>orderitem;
	
	
	

}
