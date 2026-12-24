package org.listeners;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.pojo.Category;
import org.pojo.Product;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ContextHandler implements ServletContextListener {
	
	SessionFactory hibernateSessionFactory;
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		if(hibernateSessionFactory != null)
			hibernateSessionFactory.close();
		
	}

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		
		Properties props = new Properties();
		try {
			props.load(new FileInputStream("src/main/java/hibernate.properties"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		Configuration hibernateConfiguration = new Configuration();
		hibernateConfiguration.setProperties(props);
		hibernateConfiguration.addAnnotatedClass(Category.class);
		hibernateConfiguration.addAnnotatedClass(Product.class);
		hibernateSessionFactory = hibernateConfiguration.buildSessionFactory();
		sce.getServletContext().setAttribute("hibernateSessionFactory", hibernateSessionFactory);
		
	}
	
}
