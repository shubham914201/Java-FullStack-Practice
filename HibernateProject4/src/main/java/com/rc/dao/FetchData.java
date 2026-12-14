package com.rc.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rc.dto.Bike;

public class FetchData {
	
	public static void main(String[] args) {
	Configuration cfg=new Configuration();
	cfg.configure();
	
	SessionFactory sf=cfg.buildSessionFactory();
	Session session=sf.openSession();

    Transaction tx =session.beginTransaction();
	
	// to fetch data based on id
	Bike bike=session.find(Bike.class,101);
	
	// to fecth multiple data
	
	List<Bike> bikes=session.createQuery("From Bike",Bike.class).list();
	
	for(Bike b:bikes ) {
		System.out.println(b);
	}
	
	tx.commit();
	session.close();
	sf.close();
	
  }
}
