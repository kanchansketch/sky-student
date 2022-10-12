package com.skystudent.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Payment {
	@Id
	private Long id=1L;
	private Integer price=50;
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}
	
	public Payment setPayment(Integer price) {
		this.price=price;
		return this;
	}

	@Override
	public String toString() {
		return "Payment [price=" + price + "]";
	}
	

}
