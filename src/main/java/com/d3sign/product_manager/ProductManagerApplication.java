package com.d3sign.product_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ProductManagerApplication {
	public static void main(String[] args) {
		SpringApplication.run(ProductManagerApplication.class, args);
	}

}
