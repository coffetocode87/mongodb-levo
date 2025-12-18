package com.fahrul.spring.levo.test.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fahrul.spring.levo.test.model.Product;
import com.fahrul.spring.levo.test.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	
    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }

    
    @GetMapping("/{id}")
    public Product getById(@PathVariable String id) {
        return productService.getById(id);
    }

    
    @PostMapping
    public String create(
            @RequestParam String name,
            @RequestParam String price) {

        productService.create(name, price);
        return "Product created";
    }

    
    @PutMapping
    public String update(
           @RequestBody Product product) {

        productService.update(String.valueOf(product.getId()),product.getName(),String.valueOf(product.getPrice()));
        return "Product updated";
    }

    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        productService.delete(id);
        return "Product deleted";
    }

}
