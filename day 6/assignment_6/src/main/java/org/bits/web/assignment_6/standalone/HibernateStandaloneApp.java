package org.bits.web.assignment_6.standalone;

import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;
import org.bits.web.assignment_6.entity.Category;
import org.bits.web.assignment_6.entity.Product;
import org.bits.web.assignment_6.entity.ProductId;
import org.bits.web.assignment_6.entity.Users;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HibernateStandaloneApp {

    public static void main(String[] args) throws Exception {
        // 1. Programmatic + hibernate.properties configuration
        Configuration hibernateConfiguration = new Configuration();
        Properties props = new Properties();
        props.load(new FileInputStream("hibernate.properties"));
        hibernateConfiguration.setProperties(props);

        // Alternative 1A: Without external file
        // props.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        // props.setProperty("hibernate.connection.url", "jdbc:mysql://localhost/dac_aug");
        // props.setProperty("hibernate.connection.username", "dac1");
        // props.setProperty("hibernate.connection.password", "dac@1234");
        // props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        // props.setProperty("hibernate.hbm2ddl.auto", "validate");
        // props.setProperty("hibernate.show_sql", "true");

        // Alternative 1B: Using XML configuration file
        // hibernateConfiguration.configure("first.cfg.xml");

        hibernateConfiguration.addAnnotatedClass(Users.class);
        hibernateConfiguration.addAnnotatedClass(Category.class);
        hibernateConfiguration.addAnnotatedClass(Product.class);

        try (SessionFactory hibernateFactory = hibernateConfiguration.buildSessionFactory();
             Session hibernateSession = hibernateFactory.openSession()) {

            // 2. Find user by primary key
            Users user = hibernateSession.find(Users.class, "cdac");
            System.out.println("Found user: " + (user != null ? user.getName() : "none"));

            // 3. Persist Category & Product (@EmbeddedId)
            Transaction tx = hibernateSession.beginTransaction();
            Category newCat = new Category(0, "Electronics", "elec.jpg", "Gadgets and devices");
            hibernateSession.persist(newCat);

            ProductId pid = new ProductId(1, 3);
            Product prod = new Product(pid, "Samsung TV", "Smart 4K TV", "tv.jpg", 50000.00f);
            hibernateSession.persist(prod);
            tx.commit();
            System.out.println("Records saved.");

            // 4. HQL queries
            List<Users> allUsers = hibernateSession.createQuery("from Users", Users.class).getResultList();
            for (Users u : allUsers) {
                System.out.println(u.getUserName() + " | " + u.getName() + " | " + u.getEmail());
            }

            // 5. Named Queries
            Query<Users> authQuery = hibernateSession.createNamedQuery("authenticate", Users.class);
            authQuery.setParameter(1, "cdac");
            authQuery.setParameter(2, "cdac");
            Users authUser = authQuery.getSingleResultOrNull();
            System.out.println(authUser != null ? "Authenticated: " + authUser.getName() : "ouch");

            List<Object[]> profiles = hibernateSession
                .createNamedQuery("basicProfile", Object[].class)
                .getResultList();
            for (Object[] row : profiles) {
                System.out.println(row[0] + " / " + row[1]);
            }
        }
    }
} 