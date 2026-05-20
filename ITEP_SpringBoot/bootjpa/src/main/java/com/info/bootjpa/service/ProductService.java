package com.info.bootjpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.info.bootjpa.Entity.Product;
import com.info.bootjpa.repo.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductService {
	private final ProductRepository productRepository;

	@Autowired
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Transactional
	public Product saveProduct(Product p) {
		return productRepository.save(p);
	}

}
