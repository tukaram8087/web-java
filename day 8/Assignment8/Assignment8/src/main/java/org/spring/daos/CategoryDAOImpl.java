package org.spring.daos;

import java.util.Iterator;

import org.spring.beans.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@PropertySource("classpath:db.properties")
public class CategoryDAOImpl implements CategoryDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	Environment env;
	
	String sqlcreateCategory;
	String sqlgetCategory;
	String sqlgetAllCategories;
	
	@PostConstruct
	public void initialize()
	{
		sqlcreateCategory = env.getProperty("sql.createCategory");
		sqlgetCategory = env.getProperty("sql.getCategory");
		sqlgetAllCategories = env.getProperty("sql.getAllCategories");
		
	}
	
	@PreDestroy
	public void destroy()
	{
		System.out.println("Destroy method called...!!!");
	}
	
	@Override
	public void createCategory(Category objCategory) {
		
		jdbcTemplate.update(sqlcreateCategory, objCategory.getCategoryId(),objCategory.getCategoryName(),objCategory.getDescription());
		
	}

	@Override
	public Category getCategoryById(int categoryId) {
		return null;
	}

	@Override
	public Iterator<Category> getAllCategories() {
		
		return jdbcTemplate.query(sqlgetAllCategories, (rs,rowNum) -> {
			Category objCategory = new Category();
			
			objCategory.setCategoryId(rs.getInt(1));
			objCategory.setCategoryName(rs.getString(2));
			objCategory.setDescription(rs.getString(3));
			
			return objCategory;
		}).iterator();
		
	
	}

	
	
}
