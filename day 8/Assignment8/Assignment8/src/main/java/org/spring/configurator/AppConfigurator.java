package org.spring.configurator;

import javax.sql.DataSource;

import org.spring.beans.Category;
import org.spring.beans.Product;
import org.spring.daos.CategoryDAOImpl;
import org.spring.daos.ProductDAOImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@PropertySource("classpath:db.properties")
public class AppConfigurator {

	@Bean
	public Category objCategory()
	{
		return new Category();
	}
	
	@Bean
	public CategoryDAOImpl objCategoryDAOImpl()
	{
		return new CategoryDAOImpl();
	}
	
	@Bean
	public Product objProduct()
	{
		return new Product();
	}
	
	@Bean
	public ProductDAOImpl objProductDAOImpl()
	{
		return new ProductDAOImpl();
	}
	
	@Bean
	public DataSource dataSource(
			@Value("${db.username}") String username,
			@Value("${db.password}") String password,
			@Value("${db.url}") String url)
	{
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setUsername(username);
		dataSource.setPassword(password);
		dataSource.setUrl(url);
		
		return dataSource;
	}
	
	@Bean
	public JdbcTemplate jdbcTemplate(DataSource datasource)
	{
		return new JdbcTemplate(datasource);
	}
	
}
