package com.rc.project1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rc.sessions.Product;

public class Main {
     public static void main(String[] args) {
    	 Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
               
         SessionFactory sf=cfg.buildSessionFactory();
         
         Session session=sf.openSession();
         
         Transaction tx=session.beginTransaction();
         
         AC ac = new AC(45, "Bluestar", 1000);

         session.persist(ac);
         tx.commit();
         session.close();
         sf.close();
         System.out.println("Inserted Sucessfully");

	}
}
