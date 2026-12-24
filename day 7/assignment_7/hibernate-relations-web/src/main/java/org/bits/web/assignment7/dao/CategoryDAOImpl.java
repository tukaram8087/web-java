package org.bits.web.assignment7.dao;

import java.util.List;
import org.bits.web.assignment7.entity.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import jakarta.servlet.ServletContext;

public class CategoryDAOImpl implements CategoryDAO {

    private final ServletContext application;

    public CategoryDAOImpl(ServletContext application) {
        this.application = application;
    }

    @Override
    public List<Category> getAllCategories() {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            return hibernateSession.createQuery("from Category", Category.class).getResultList();
        }
    }
}
