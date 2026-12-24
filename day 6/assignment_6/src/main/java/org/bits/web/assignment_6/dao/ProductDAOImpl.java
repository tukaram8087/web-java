package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Product;
import org.bits.web.assignment_6.entity.ProductId;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import jakarta.servlet.ServletContext;

public class ProductDAOImpl implements ProductDAO {

    private final ServletContext application;

    public ProductDAOImpl(ServletContext application) {
        this.application = application;
    }

    @Override
    public List<Product> getAllProducts() {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            Query<Product> query = hibernateSession.createQuery("from Product", Product.class);
            return query.getResultList();
        }
    }

    @Override
    public List<Product> getProductsByCategoryId(int categoryId) {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            Query<Product> query = hibernateSession.createQuery(
                "from Product p where p.pid.categoryId = :catId", Product.class
            );
            query.setParameter("catId", categoryId);
            return query.getResultList();
        }
    }

    @Override
    public Product getProductById(ProductId id) {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            return hibernateSession.find(Product.class, id);
        }
    }
}