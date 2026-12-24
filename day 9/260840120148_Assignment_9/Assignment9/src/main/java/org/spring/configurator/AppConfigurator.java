package org.spring.configurator;

import javax.sql.DataSource;

import org.spring.beans.Category;
import org.spring.beans.Product;
import org.spring.beans.Users;
import org.spring.daos.CategoryDAO;
import org.spring.daos.CategoryDAOImpl;
import org.spring.daos.ProductDAO;
import org.spring.daos.ProductDAOImpl;
import org.spring.daos.UsersDAO;
import org.spring.daos.UsersDAOImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages = {"org.spring.controllers","org.spring.beans"})
@EnableWebMvc
@PropertySource("classpath:db.properties")
public class AppConfigurator implements WebMvcConfigurer{
	
	@Bean
	public ViewResolver viewResolver()
	{
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		
		return resolver;
	}
	
	@Bean
	public Users objUser()
	{
		return new Users();
	}
	
	@Bean
	public Category objCategory()
	{
		return new Category();
	}
	
	@Bean
	public Product objProduct()
	{
		return new Product();
	}
	
	@Bean
	public UsersDAO usersDAO()
	{
		return new UsersDAOImpl();
	}
	
	@Bean
	public CategoryDAO categoryDAO()
	{
		return new CategoryDAOImpl();
	}
	
	@Bean
	public ProductDAO productDAO()
	{
		return new ProductDAOImpl();
	}

	@Bean
	public DataSource dataSource(@Value("${db.username}") String username,@Value("${db.password}") String password,@Value("${db.url}") String url)
	{
		DriverManagerDataSource datasource = new DriverManagerDataSource();
		datasource.setUsername(username);
		datasource.setPassword(password);
		datasource.setUrl(url);
		
		return datasource;
	}
	
	@Bean
	public JdbcTemplate jdbcTemplate(DataSource datasource)
	{
		return new JdbcTemplate(datasource);
	}
	
}
