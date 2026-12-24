package org.bits.web.assignment_6.listener;

import java.util.Enumeration;
import java.util.Properties;
import org.bits.web.assignment_6.dao.CategoryDAO;
import org.bits.web.assignment_6.dao.CategoryDAOImpl;
import org.bits.web.assignment_6.dao.ProductDAO;
import org.bits.web.assignment_6.dao.ProductDAOImpl;
import org.bits.web.assignment_6.dao.UserDAO;
import org.bits.web.assignment_6.dao.UserDAOImpl;
import org.bits.web.assignment_6.entity.Category;
import org.bits.web.assignment_6.entity.Product;
import org.bits.web.assignment_6.entity.Users;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationHandler implements ServletContextListener {

    private SessionFactory hibernateFactory;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();
        Properties props = new Properties();
        Enumeration<String> hiberProp = application.getInitParameterNames();

        while (hiberProp.hasMoreElements()) {
            String propName = hiberProp.nextElement();
            if (propName.startsWith("hibernate.")) {
                props.setProperty(propName, application.getInitParameter(propName));
            }
        }

        Configuration hibernateConfiguration = new Configuration();
        hibernateConfiguration.setProperties(props);
        hibernateConfiguration.addAnnotatedClass(Users.class);
        hibernateConfiguration.addAnnotatedClass(Category.class);
        hibernateConfiguration.addAnnotatedClass(Product.class);

        hibernateFactory = hibernateConfiguration.buildSessionFactory();
        application.setAttribute("hibernateFactory", hibernateFactory);

        UserDAO userDAO = new UserDAOImpl(application);
        CategoryDAO categoryDAO = new CategoryDAOImpl(application);
        ProductDAO productDAO = new ProductDAOImpl(application);

        application.setAttribute("userDAO", userDAO);
        application.setAttribute("categoryDAO", categoryDAO);
        application.setAttribute("productDAO", productDAO);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (hibernateFactory != null) {
            hibernateFactory.close();
        }
    }
}