package com.tharshihan.e_commerce_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class
})
public class ECommerceSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(ECommerceSpringApplication.class, args);
	}

	@RestController
	public static class Hello{
		public Hello(){
			System.out.println("Ecommerce is connected");
		}

		@GetMapping("/hi")
		public String sayHello(){
			return "Hello E-commerce";
		}
	}

	@RequestMapping("/hello")
	public String sayHello(){
		return "index.html";
	}

}
