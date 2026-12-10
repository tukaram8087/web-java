package dev.tukaram.FirstHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      Configuration hibernateConfiguration = new Configuration();
      
      hibernateConfiguration.configure("first.cfg.xml");
      SessionFactory hibernateFactory = hibernateConfiguration.buildSessionFactory();
      
      Session hibernateSession = hibernateFactory.openSession();
    }
}
