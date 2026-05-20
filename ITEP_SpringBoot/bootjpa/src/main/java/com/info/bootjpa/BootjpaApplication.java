package com.info.bootjpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.info.bootjpa.Entity.Product;
import com.info.bootjpa.service.ProductService;

@SpringBootApplication
public class BootjpaApplication {
	
	private final ProductService productService;
	
	BootjpaApplication(ProductService productService){
		this.productService = productService;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BootjpaApplication.class, args);
		ProductService productService = context.getBean(ProductService.class);
        
		Product p = new Product();
		p.setTitle("Realme C23");
		p.setBrand("Redmi");
		p.setPrice(30000);
		p.setDiscount(2.5f);
		
		Product dbProduct = productService.saveProduct(p);
		if(dbProduct != null)
			System.out.println("Product saved...");
		else
			System.out.println("Not saved..");
	}

}
