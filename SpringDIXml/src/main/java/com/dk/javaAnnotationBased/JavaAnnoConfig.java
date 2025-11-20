package com.dk.javaAnnotationBased;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.dk.javaAnnotationBased")
public class JavaAnnoConfig {

	// @Bean(name ="com")
	// @Bean(name ={"com","laptop","beast"})
	// @Scope("prototype")

//	@Bean
//	public Employee empMethod(Computer com) {//@Qualifier("desktop1")
//		Employee obj = new Employee();
//		obj.setAge(25);
//		obj.setCom(com); // loosely coupled
//		return obj;
//	}
//
//	@Bean
//	@Primary
//	public Laptop laptop1() {
//		return new Laptop();
//	}
//
//	@Bean
//	public Desktop desktop1() {
//		return new Desktop();
//	}

}
