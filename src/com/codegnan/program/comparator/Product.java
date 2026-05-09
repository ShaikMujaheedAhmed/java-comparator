package com.codegnan.program.comparator;

public class Product {

	private int productId;
	private int productPrice;
	private String productName;
	public Product(int productId, int productPrice, String productName) {
		super();
		this.productId = productId;
		this.productPrice = productPrice;
		this.productName = productName;
	}
	public Product() {
		super();
	}
	public int getProductId() {
		return productId;
	}
	public int getProductPrice() {
		return productPrice;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	
	
}
