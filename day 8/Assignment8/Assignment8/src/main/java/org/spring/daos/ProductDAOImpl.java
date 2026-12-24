package org.spring.daos;

import java.util.Iterator;

import org.spring.beans.Category;
import org.spring.beans.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@PropertySource("classpath:db.properties")
public class ProductDAOImpl implements ProductDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	Environment env;
	
	String sqlCreateProduct;
	String sqlgetProduct;
	String sqlgetAllProducts;
	
	@PostConstruct
	public void initialize()
	{
		sqlCreateProduct = env.getProperty("sql.createProduct");
		sqlgetProduct = env.getProperty("sql.getProduct");
		sqlgetAllProducts = env.getProperty("sql.getAllProducts");
	}
	
	@PreDestroy
	public void destroy()
	{
		System.out.println("Destroy of product called...!!!");
	}

	@Override
	public void createProduct(Product objProduct) {
		jdbcTemplate.update(sqlCreateProduct, objProduct.getProductId(),objProduct.getCategoryId(),objProduct.getProductName(),objProduct.getPrice());
	}

	@Override
	public Product getProductById(int productId) {
		return null;
	}

	@Override
	public Iterator<Product> getAllProducts() {
		return jdbcTemplate.query(sqlgetAllProducts, (rs,rowNum) -> {
			
			Product prod = new Product();
			prod.setProductId(rs.getInt(1));
			prod.setCategoryId(rs.getInt(2));
			prod.setProductName(rs.getString(3));
			prod.setPrice(rs.getFloat(4));
			
			return prod;
			
		}).iterator();
	}
	
	

}
