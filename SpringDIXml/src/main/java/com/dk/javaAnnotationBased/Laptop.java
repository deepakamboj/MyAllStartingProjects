package com.dk.javaAnnotationBased;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component

public class Laptop implements Computer {
	public Laptop() {
		System.out.println("Laptop object is created");
	}
	@Override
	public void compile() {
		System.out.println("Compliing through laptop");
	}

}

