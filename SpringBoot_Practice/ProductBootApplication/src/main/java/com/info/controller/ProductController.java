package com.info.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.info.entity.Product;
import com.info.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@PostMapping
	public ResponseEntity<Product> create(@RequestBody Product p){
		return ResponseEntity.status(201).body(productService.saveProduct(p));
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<List<Product>> saveAll(@RequestBody List<Product> products){
		return ResponseEntity.ok(productService.saveAll(products));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		return ResponseEntity.ok(productService.getProduct(id));
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> getAll(){
		return ResponseEntity.ok(productService.getAll());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Product> delete(@PathVariable int id){
		return ResponseEntity.ok(productService.deleteProduct(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Product> update(@PathVariable int id, @RequestBody Product p){
		return ResponseEntity.ok(productService.updateProduct(id, p));
	}
	
	@GetMapping("/sort/{field}")
	public ResponseEntity<List<Product>> sort(@PathVariable String field){
		return ResponseEntity.ok(productService.getSorted(field));
	}
	
	@GetMapping("/page")                     //-->http://localhost:8080/product/page?page=0&size=3
	public ResponseEntity<Page<Product>> pagination(@RequestParam int page,@RequestParam int size){
		return ResponseEntity.ok(productService.getPaginated(page, size));
	}
	
}

