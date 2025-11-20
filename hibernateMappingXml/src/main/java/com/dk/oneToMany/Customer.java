package com.dk.oneToMany;

public class Customer {
	private int customerId;
	private String customerName;
	private int foreignvenId;
	
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getForeignvenId() {
		return foreignvenId;
	}
	public void setForeignvenId(int foreignvenId) {
		this.foreignvenId = foreignvenId;
	}

}
