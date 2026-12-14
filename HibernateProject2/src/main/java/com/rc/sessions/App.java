package com.rc.sessions;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
   //        System.out.println( "Hello World!" );
      Configuration cfg=new Configuration();
      cfg.configure("hibernate.cfg.xml");
            
      SessionFactory sf=cfg.buildSessionFactory();
      
      Session session=sf.openSession();
      
      Transaction tx=session.beginTransaction();
      
      Product p1=new Product(101,"mobile",50000);
      
      session.persist(p1);
      tx.commit();
      session.close();
      sf.close();
      System.out.println("Inserted Sucessfully");
      
          
    }
}
