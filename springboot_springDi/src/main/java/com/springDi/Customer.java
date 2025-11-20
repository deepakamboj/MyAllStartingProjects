package com.springDi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {

	public void purchase() {
		System.out.println("purchasing");
	}

	@Autowired
	Laptop laptop;

	public void property() {
		laptop.model();
	}
}
