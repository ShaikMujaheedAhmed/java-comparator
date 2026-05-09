package com.codegnan.program.comparator;

public class Order {
	private int orderId;
	private int orderPrice;
	private String orderName;
	
	public Order(int orderId,int orderPrice,String orderName) {
		this.orderId=orderId;
		this.orderPrice = orderPrice;
		this.orderName = orderName;
	}

	public Order() {
		
	}

	public int getOrderId() {
		return orderId;
	}

	public int getOrderPrice() {
		return orderPrice;
	}

	public String getOrderName() {
		return orderName;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public void setOrderPrice(int orderPrice) {
		this.orderPrice = orderPrice;
	}

	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}
	
	
	
}
