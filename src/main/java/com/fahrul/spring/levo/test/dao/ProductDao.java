package com.fahrul.spring.levo.test.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.fahrul.spring.levo.test.model.Product;

@Repository
public class ProductDao {
	
	private final JdbcTemplate jdbcTemplate;
	
	public ProductDao(JdbcTemplate jdbcTemplate ) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Product> findAll(){
		String sql = "SELECT * FROM product";
		return jdbcTemplate.query(sql, (rs,rowNum)->
		new Product(rs.getInt("id"),
				rs.getString("name"),
				rs.getInt("price")));
		
	}
	
	public Product findById(String id) {
		String sql = "SELECT * FROM product WHERE id = " + id;
		return jdbcTemplate.queryForObject(sql, (rs,rowNum)-> 
		new Product(rs.getInt("id"),
				rs.getString("name"),
				rs.getInt("price")));
	}
	
	
	
	public void insert(String name, String price) {
		String sql = "INSERT INTO product(name, price) VALUES('"+ name+"',"+price + ")";
		jdbcTemplate.execute(sql);
	}
	
	public void update(String id, String name, String price) {
	    String sql = "UPDATE product SET name = '" 
	               + name + "', price = " 
	               + price + " WHERE id = " + id;
	    jdbcTemplate.execute(sql);
	}

	
	public void delete(String id) {
		String sql = "DELETE FROM product WHERE id = "+ id;
		jdbcTemplate.execute(sql);
	}

}
