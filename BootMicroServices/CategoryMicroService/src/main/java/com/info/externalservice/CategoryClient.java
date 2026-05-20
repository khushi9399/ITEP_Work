package com.info.externalservice;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.info.dto.CategoryDTO;
import com.info.entity.Category;

@FeignClient(
		name = "category-service",
		url = "https://dummyjson.com")
public interface CategoryClient {
    
	@GetMapping("/products/categories")
	List<CategoryDTO> getCategories();
}
