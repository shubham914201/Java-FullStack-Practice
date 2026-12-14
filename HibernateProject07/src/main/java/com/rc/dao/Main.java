package com.rc.dao;
import com.rc.dto.PanCard;
import com.rc.dto.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
public class Main {


		
		public static void main(String[] args) {
		  EntityManagerFactory entityManagerFactory;
		  
		  entityManagerFactory = Persistence.createEntityManagerFactory("PAN_Card");
		  EntityManager entityManager = entityManagerFactory.createEntityManager();
		  EntityTransaction entityTransaction = entityManager.getTransaction();
		  
		  Person p1 = new Person();
		  p1.setId(101);
		  p1.setName("Chethan");
		  p1.setAge(23);
		  PanCard pn1= new PanCard();
		  pn1.setId(1001);
		  pn1.setNumber("ETP2123G");
		  pn1.setAddress("Banglore");
		  p1.setPancard(pn1);
		  
		  	entityTransaction.begin();
	  		entityManager.persist(p1);
	  		entityTransaction.commit();
		}

	}