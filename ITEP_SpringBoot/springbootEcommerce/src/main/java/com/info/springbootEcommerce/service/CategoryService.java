package com.info.springbootEcommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.info.springbootEcommerce.dto.CategoryResponseDTO;
import com.info.springbootEcommerce.dto.ProductResponseDTO;
import com.info.springbootEcommerce.entity.Category;
import com.info.springbootEcommerce.entity.Product;
import com.info.springbootEcommerce.exception.ResourceNotFoundException;
import com.info.springbootEcommerce.repo.CategoryRepository;
import com.info.springbootEcommerce.repo.ProductRepository;

@Service
public class CategoryService {
	
	private CategoryRepository categoryRepo;
	private ProductRepository productRepo;
	
	public CategoryService(CategoryRepository categoryRepo,ProductRepository productRepo) {
		this.categoryRepo = categoryRepo;
		this.productRepo = productRepo;
	}
	
   @Transactional
   public CategoryResponseDTO save(Category category) {
	   Category dbCategory = categoryRepo.save(category);
	   CategoryResponseDTO dto = new CategoryResponseDTO();
	   dto.setId(dbCategory.getId());
	   dto.setCategoryName(dbCategory.getCategoryName());
	   return dto;
   } 
   
   public List<CategoryResponseDTO> saveInBulk(List<Category> category) {
	  List<Category> list = categoryRepo.saveAll(category);
	  List<CategoryResponseDTO> dtoList = new ArrayList<CategoryResponseDTO>();
	  
	  for(Category c : list){
		  CategoryResponseDTO categoryDTO = new CategoryResponseDTO();
		  categoryDTO.setId(c.getId());
		  categoryDTO.setCategoryName(c.getCategoryName());
		  dtoList.add(categoryDTO);
       }
	  return dtoList;
   }
   
   public List<CategoryResponseDTO> fetchCategories(){
	    List<Category> list = categoryRepo.findAll();
	   List<CategoryResponseDTO> dtoList = new ArrayList<CategoryResponseDTO>();
	   
	   for(Category c : list) {
		   CategoryResponseDTO categoryDTO = new CategoryResponseDTO();
		   categoryDTO.setId(c.getId());
		   categoryDTO.setCategoryName(c.getCategoryName());
		   dtoList.add(categoryDTO);
	   }
	   return dtoList;
   }
   
   public CategoryResponseDTO fetchCategoryById(int categoryId) {
	  Category dbCategory = categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found"));
	   CategoryResponseDTO dto = new CategoryResponseDTO();
	   dto.setId(dbCategory.getId());
	   dto.setCategoryName(dbCategory.getCategoryName());
	   return dto;
   }
   
   public List<ProductResponseDTO> getProductPerPage(int page, int size){
	   Pageable pageable = PageRequest.of(page, size);
	   
	   Page<Product> pageItem = productRepo.findAll(pageable);
	   
	   List<Product> productList = pageItem.get().toList();
	   List<ProductResponseDTO> dtoList = new ArrayList<>();
	   for(Product p : productList) {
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
