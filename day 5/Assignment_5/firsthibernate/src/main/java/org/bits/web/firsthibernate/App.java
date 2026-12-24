package org.bits.web.firsthibernate;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.bits.web.firsthibernate.beans.Category;
import org.bits.web.firsthibernate.beans.Users;

public class App {

    public static void main(String[] args) {
        Configuration hibernateConfiguration = new Configuration();
        hibernateConfiguration.configure("first.cfg.xml");

        try (SessionFactory hibernateFactory = hibernateConfiguration.buildSessionFactory();
             Session hibernateSession = hibernateFactory.openSession()) {

            Users foundUser = hibernateSession.find(Users.class, "cdac");
            System.out.println("Fetched User: " + foundUser);

            Transaction txCategory = hibernateSession.beginTransaction();
            Category newCategory = new Category("Electronics", "Gadgets and devices", "images/electronics.png");
            hibernateSession.persist(newCategory);
            txCategory.commit();
            System.out.println("Category saved with ID: " + newCategory.getCategoryId());

            Category fetchedCategory = hibernateSession.find(Category.class, newCategory.getCategoryId());
            System.out.println("Fetched Category: " + fetchedCategory);

            List<Category> categories = hibernateSession.createQuery("from Category", Category.class).getResultList();
            System.out.println("All Categories:");
            for (Category c : categories) {
                System.out.println("  " + c);
            }
        }
    }
}