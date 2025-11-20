package com.dk.javaAnnotationBased;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
//@Scope("prototype")
public class Desktop implements Computer {
	
	public Desktop() {
		System.out.println("Desktop object is created");
	}
	@Override
	public void compile() {
		System.out.println("compiling through Desktop");

	}
}
