package com.rc.session;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rc.session.Fan;

public class fetchData {
	
	public static void main(String[] args) {
     Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
    
     SessionFactory sf=cfg.buildSessionFactory();
    
     Session session=sf.openSession();
    
     Transaction tx=session.beginTransaction();
	
     String sql="select * from fan where price > :price";
	
	 List<Fan> fans=session.createNativeQuery(sql,Fan.class)
	                 		.setParameter("price", 2000)
			                .list();
	               
	
	for(Fan f:fans ) {
		System.out.println(f);
	}
	
	tx.commit();
	session.close();
	sf.close();
   }
}
