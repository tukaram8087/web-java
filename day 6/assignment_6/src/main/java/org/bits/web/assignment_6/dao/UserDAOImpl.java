package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Users;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import jakarta.servlet.ServletContext;

public class UserDAOImpl implements UserDAO {

    private final ServletContext application;

    public UserDAOImpl(ServletContext application) {
        this.application = application;
    }

    @Override
    public Users authenticate(String userName, String password) {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            Query<Users> query = hibernateSession.createNamedQuery("authenticate", Users.class);
            query.setParameter(1, userName);
            query.setParameter(2, password);
            return query.getSingleResultOrNull();
        }
    }

    @Override
    public List<Users> getAllUsers() {
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            Query<Users> query = hibernateSession.createNamedQuery("allusers", Users.class);
            return query.getResultList();
        }
    }
}