package com.fahrul.spring.levo.test.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fahrul.spring.levo.test.dao.ProductDao;
import com.fahrul.spring.levo.test.model.Product;

@Service
public class ProductService {
	
	private final ProductDao productDao;
	
	public ProductService (ProductDao productDao) {
		this.productDao = productDao;
	}
	
	
	public List<Product> getAll(){
		return productDao.findAll();
	}
	
	public Product getById(String id) {
		return productDao.findById(id);
	}
	
	public void create(String name,String price) {
		productDao.insert(name, price);
	}
	
	public void update(String id,String name,String price) {
		productDao.update(id, name, price);
	}
	public void delete(String id) {
		productDao.delete(id);
	}

}
