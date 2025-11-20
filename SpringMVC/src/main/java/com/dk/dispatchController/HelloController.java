package com.dk.dispatchController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
	@RequestMapping("/hello")
	
	public ModelAndView sayHello() {
		ModelAndView mv = new ModelAndView("index");
		mv.addObject("message", "Hello, This message from SpringMVC world");
		
		return mv;

		// sencond way--> we can write it within the return statement
		// return new ModelAndView("hello","message","Hello, This message from SpringMVC world");
	}

}
