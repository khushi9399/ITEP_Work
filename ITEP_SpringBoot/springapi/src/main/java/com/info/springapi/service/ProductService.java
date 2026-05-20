package com.info.springapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.info.springapi.entity.Product;
import com.info.springapi.repo.ProductRepository;

@Service
public class ProductService {

	private ProductRepository productRepo;
	
	@Autowired
	public ProductService(ProductRepository productRepo){
		this.productRepo = productRepo;
	}
	
	public Product saveProduct(Product p){
		return productRepo.save(p);
	} 
	
	public Product getProduct(int id){
		Product dbProduct = this.productRepo.findById(id).orElse(null);
		return dbProduct;
	}
	
	public List<Product> getAllProducts(){
		return productRepo.findAll();
	}
	
}
