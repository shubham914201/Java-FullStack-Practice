package com.rc.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.rc.dto.Laptop;
import com.rc.utils.HibernateUtil;

public class LaptopDao {

    static Session session;
    static Transaction transaction;

    public static void createSession() {
        session = HibernateUtil.getSessionFactory().openSession();
    }

    public static void closeSession() {
        session.close();
    }

    // Insert
    public static void insertData(Laptop laptop) {

        transaction = session.beginTransaction();

        session.persist(laptop);

        transaction.commit();

        System.out.println("Inserted Successfully");
    }

    // Fetch All
    public static void fetchAllData() {

        List<Laptop> list =
                session.createQuery("from Laptop", Laptop.class).list();

        for(Laptop l : list) {
            System.out.println(l);
        }
    }

    // Delete
    public static void deleteData(int id) {

        transaction = session.beginTransaction();

        Laptop laptop = session.find(Laptop.class,id);

        if(laptop!=null) {

            session.remove(laptop);

            transaction.commit();

            System.out.println("Deleted Successfully");
        }
        else {
            System.out.println("Record Not Found");
        }
    }

    // Update
    public static void updateData(int id,double price) {

        transaction = session.beginTransaction();

        Laptop laptop = session.find(Laptop.class,id);

        if(laptop!=null) {

            laptop.setPrice(price);

            session.merge(laptop);

            transaction.commit();

            System.out.println("Updated Successfully");
        }
        else {
            System.out.println("Record Not Found");
        }
    }
}