package org.bits.web.assignment7.listener;

import java.util.Enumeration;
import java.util.Properties;
import org.bits.web.assignment7.dao.CategoryDAOImpl;
import org.bits.web.assignment7.entity.Category;
import org.bits.web.assignment7.entity.Product;
import org.bits.web.assignment7.entity.Users;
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
        Enumeration<String> params = application.getInitParameterNames();
        while (params.hasMoreElements()) {
            String name = params.nextElement();
            if (name.startsWith("hibernate.")) {
                props.setProperty(name, application.getInitParameter(name));
            }
        }
        Configuration cfg = new Configuration();
        cfg.setProperties(props);
        cfg.addAnnotatedClass(Users.class);
        cfg.addAnnotatedClass(Category.class);
        cfg.addAnnotatedClass(Product.class);

        hibernateFactory = cfg.buildSessionFactory();
        application.setAttribute("hibernateFactory", hibernateFactory);
        application.setAttribute("categoryDAO", new CategoryDAOImpl(application));
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (hibernateFactory != null) {
            hibernateFactory.close();
        }
    }
}
