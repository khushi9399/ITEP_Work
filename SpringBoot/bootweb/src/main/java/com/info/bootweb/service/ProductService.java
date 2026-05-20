package com.info.bootweb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.info.bootweb.entity.Product;
import com.info.bootweb.repo.ProductRepository;

@Service
public class ProductService {
   private ProductRepository productRepo;
   
   @Autowired
   public ProductService(ProductRepository productRepo){
	   this.productRepo = productRepo;
   }
   
   public Product saveProduct(Product p) {
	   return this.productRepo.save(p);
   }
}
