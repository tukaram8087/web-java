package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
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
            Query<Category> allCategories = hibernateSession.createQuery("from Category", Category.class);
            return allCategories.getResultList();
        }
    }

    @Override
    public Category getCategoryById(int categoryId) {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            return hibernateSession.find(Category.class, categoryId);
        }
    }
}