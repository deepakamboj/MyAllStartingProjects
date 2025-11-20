package com.deepa.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@RequestMapping("/msg")
	public String message() {
		return "hello, springboot";
	}

}
