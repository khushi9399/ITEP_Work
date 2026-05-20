package com.info.springbootEcommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.info.springbootEcommerce.dto.ProductResponseDTO;
import com.info.springbootEcommerce.entity.Category;
import com.info.springbootEcommerce.entity.Product;
import com.info.springbootEcommerce.exception.ResourceNotFoundException;
import com.info.springbootEcommerce.repo.CategoryRepository;
import com.info.springbootEcommerce.repo.ProductRepository;

@Service
public class ProductService {
	private ProductRepository productRepo;
	private CategoryRepository categoryRepo;
	
	public ProductService(ProductRepository productRepo , CategoryRepository categoryRepo) {
		this.productRepo = productRepo;
		this.categoryRepo = categoryRepo;
	}
    
	@Transactional
	public ProductResponseDTO save(int categoryId, Product product) {
		Category dbCategory = categoryRepo.findById(categoryId).orElseThrow(() ->new ResourceNotFoundException("Category not found"));
		
		product.setCategory(dbCategory);
		
		Product dbProduct = productRepo.save(product);
		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(dbProduct.getId());
		dto.setCategoryId(categoryId);
		dto.setCategoryName(dbCategory.getCategoryName());
		dto.setTitle(dbProduct.getTitle());
		dto.setPrice(dbProduct.getPrice());
		dto.setBrand(dbProduct.getBrand());
		return dto;
	}
	
	public List<ProductResponseDTO> saveInBulk(int categoryId, List<Product> list){
		Category dbCategory = categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found"));
		for(Product p : list) 
			p.setCategory(dbCategory);
		
		
	List<Product> dbProductList = productRepo.saveAll(list);
	
	List<ProductResponseDTO> dtoList = new ArrayList<>();
	
	for(Product p : dbProductList) {
		ProductResponseDTO productDTO = new ProductResponseDTO();
		productDTO.setId(p.getId());
   	    productDTO.setTitle(p.getTitle());
   	    productDTO.setPrice(p.getPrice());
        productDTO.setBrand(p.getBrand());
   	    productDTO.setCategoryId(p.getCategory().getId());
   	    productDTO.setCategoryName(p.getCategory().getCategoryName());
   	    dtoList.add(productDTO);
	}
	return dtoList;
	
	}
}
