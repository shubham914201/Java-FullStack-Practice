package com.rc.sweetdao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class MainClass {
public static void main(String[] args) {
	 /* Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
	    
	    SessionFactory sf=cfg.buildSessionFactory();
	    
	    Session session=sf.openSession();
	    
	    Transaction tx=session.beginTransaction();
		
	    String sql="select * from fan where price > :price";
		
		List<Sweets> sweets=session.createQuery(sql,Sweets.class)
				.list();
		               
		
		for(Sweets s:sweets ) {
			System.out.println(s);
		}
		
		tx.commit();
		session.close();
		sf.close();
		
		*/
	
   /*	Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
    
    SessionFactory sf=cfg.buildSessionFactory();
    
    Session session=sf.openSession();
    
    Transaction tx=session.beginTransaction();
	
    String hql3 = "FROM Sweets WHERE price > :price";
	
	List<Sweets> sweets=session.createQuery(hql3,Sweets.class)
			.setParameter("price",200)
			.list();
	               
	
	for(Sweets s:sweets ) {
		System.out.println(s);
	}
	
	tx.commit();
	session.close();
	sf.close(); */
	
   /*Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
    
    SessionFactory sf=cfg.buildSessionFactory();
    
    Session session=sf.openSession();
    
    Transaction tx=session.beginTransaction();
	
    String hql4="select name from Sweets";
	
	List<String> sweets=session.createQuery(hql4,String.class)
			.list();
	               
	
	for(String s:sweets ) {
		System.out.println(s);
	}
	
	tx.commit();
	session.close();
	sf.close();  */
	
Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
    
    SessionFactory sf=cfg.buildSessionFactory();
    
    Session session=sf.openSession();
    
    Transaction tx=session.beginTransaction();
	
 /*   String hql5="select name,price from Sweets";
	
	List<Object[]> sweets=session.createQuery(hql5,Object[].class)
			.list();
	               
	
	for(Object[] s:sweets ) {
		System.out.println(s[0]);
		System.out.println(s[1]);
	}
	
	tx.commit();
	session.close();
	sf.close();  */
    
 /*   String hql6="from Sweets where name like '%M%";
	
   	List<Sweets> sweets=session.createQuery(hql6,Sweets.class)
   			.list();
   	               
   	
   	for(Sweets s:sweets ) {
   		System.out.println(s);
   	}
   	
   	tx.commit();
   	session.close();
   	sf.close();
   	
   	*/
    
   /* String hql5="from Sweets order by price";
	
   	List<Sweets> sweets=session.createQuery(hql5,Sweets.class)
   			.list();
   	               
   	
   	for(Sweets s:sweets ) {
   		System.out.println(s);
   	}
   	
   	tx.commit();
   	session.close();
   	sf.close();
   	*/
	/* String hql9="SELECT COUNT(s) FROM Sweets s";
    Long count = session
            .createQuery(hql9, Long.class)
            .getSingleResult();
   	
   		for(Sweets s:sweets ) {
   		System.out.println(s);
   	}
   	tx.commit();
   	session.close();
   	sf.close();  */
   	
   	String hql9="from Sweets";
   	List<Sweets> sweets=session
            .createQuery(hql9, Sweets.class)
            .setFirstResult(0)
            .setMaxResults(3)
            .list();
   	
   	for(Sweets s:sweets ) {
   		System.out.println(s);
   	}
   	
   	tx.commit();
   	session.close();
   	sf.close();
}
}
