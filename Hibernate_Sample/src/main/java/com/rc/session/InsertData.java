package com.rc.session;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertData {
        public static void main(String[] args) {
        	Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
            
            SessionFactory sf=cfg.buildSessionFactory();
            
            Session session=sf.openSession();
            
            Transaction tx=session.beginTransaction();
            
            String query="INSERT INTO fan(id,brand,price,noOfWings) values(:id, :brand, :price, :noOfWings)";
            
            session.createNativeQuery(query,Fan.class)
            .setParameter("id",02)
            .setParameter("brand","havals")
            .setParameter("price",4000.0)
            .setParameter("noOfWings",3)
            .executeUpdate();
            tx.commit();
        	session.close();
        	sf.close();
            
            
            
		}
}
