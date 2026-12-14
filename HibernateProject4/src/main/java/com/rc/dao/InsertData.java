package com.rc.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rc.dto.Bike;

public class InsertData {
      public static void main(String[] args) {
    	  
    	Bike b1=new Bike(101,"Royal Infield",275000.0);
		Configuration cfg=new Configuration();
		cfg.configure();
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session session=sf.openSession();
		Transaction transaction=session.beginTransaction();
		session.persist(b1);
		transaction.commit();
		System.out.println("data inserted");
	}
}
