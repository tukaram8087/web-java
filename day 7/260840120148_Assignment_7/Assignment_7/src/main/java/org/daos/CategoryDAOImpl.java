package org.daos;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.pojo.Category;

import jakarta.persistence.Query;
import jakarta.servlet.ServletContext;

public class CategoryDAOImpl implements CategoryDAO{

	SessionFactory hibernateSessionFactory;
	Session hibernateSession;
	Query getCategories;
	public CategoryDAOImpl(ServletContext application)
	{
		hibernateSessionFactory = (SessionFactory) application.getAttribute("hibernateSessionFactory");
		hibernateSession = hibernateSessionFactory.openSession();
		getCategories = hibernateSession.createNamedQuery("allCategories",Category.class);
	}
	
	@Override
	public List<Category> getAllCategories() {
		List<Category> categoryList = getCategories.getResultList();
		return categoryList;
	}

}
