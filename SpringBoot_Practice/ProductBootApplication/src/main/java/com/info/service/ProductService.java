package com.info.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.info.entity.Product;
import com.info.exception.ResourceNotFoundException;
import com.info.repo.ProductRepository;

@Service
public class ProductService {
	private final ProductRepository productRepo;
	
	@Autowired
	public ProductService(ProductRepository productRepo) {
		this.productRepo = productRepo;
	}
	
	public Product saveProduct(Product p) {
		return productRepo.save(p);
	}
	
	public List<Product> saveAll(List<Product> products){
		return productRepo.saveAll(products);
	}
	
	public Product getProduct(int id) {
		return productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found with id: "+id));
	}
	
	public List<Product> getAll(){
		return productRepo.findAll();
	}
	
	public Product deleteProduct(int id){
	  Product dbProduct	= productRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id : "+id));
	  productRepo.delete(dbProduct);
	  return dbProduct;
	  
	}
	
	public Product updateProduct(int id, Product p) {
		Product dbProduct = productRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id: "+id));
		p.setId(id);
		return productRepo.save(p);
	}
	
	public List<Product> getSorted(String field){
		return productRepo.findAll(Sort.by(Direction.ASC, field));
	}
	
	public Page<Product> getPaginated(int page, int size){
		Pageable pageable = PageRequest.of(page, size);
		return productRepo.findAll(pageable);
	}
	
}
