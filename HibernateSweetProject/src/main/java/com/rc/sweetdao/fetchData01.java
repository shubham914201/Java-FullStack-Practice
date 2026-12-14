package com.rc.sweetdao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class fetchData01 {

    public static void main(String[] args) {

        Configuration cfg = new Configuration()
                .configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();


     /*   CriteriaBuilder cb = sf.getCriteriaBuilder();

        CriteriaQuery<Sweets> cq = cb.createQuery(Sweets.class);

        Root<Sweets> root = cq.from(Sweets.class);

        cq.select(root);

        List<Sweets> s = session.createSelectionQuery(cq).getResultList();

        for (Sweets sweet : s) {
            System.out.println(sweet);
        }

        tx.commit();

        session.close();
        sf.close();
        */
        
   /*     CriteriaBuilder cb = sf.getCriteriaBuilder();

        CriteriaQuery<Sweets> cq = cb.createQuery(Sweets.class);

        Root<Sweets> root = cq.from(Sweets.class);
         
        Predicate condition = cb.equal(root.get("price"), 150);

        cq.select(root).where(condition);

        List<Sweets> s = session.createSelectionQuery(cq).getResultList();

        for (Sweets sweet : s) {
            System.out.println(sweet);
        }

        tx.commit();

        session.close();
        sf.close();
        */
        
    /*    CriteriaBuilder cb = sf.getCriteriaBuilder();

        CriteriaQuery<Sweets> cq = cb.createQuery(Sweets.class);

        Root<Sweets> root = cq.from(Sweets.class);
         
        Predicate condition = cb.equal(root.get("name"), "mysoorpak");

        cq.select(root).where(condition);

        List<Sweets> s = session.createSelectionQuery(cq).getResultList();

        for (Sweets sweet : s) {
            System.out.println(sweet);
        }

       

        session.close();
        sf.close(); */
        
    /*    CriteriaBuilder cb = sf.getCriteriaBuilder();

        CriteriaQuery<Sweets> cq = cb.createQuery(Sweets.class);

        Root<Sweets> root = cq.from(Sweets.class);
         
        Predicate condition = cb.and(cb.equal(root.get("name"), "mysoorpak"), cb.gt(root.get("price"),150));

        cq.select(root).where(condition);

        List<Sweets> s = session.createSelectionQuery(cq).list();

        for (Sweets sweet : s) {
            System.out.println(sweet);
        }

       

        session.close();
        sf.close();
        */
        
        CriteriaBuilder cb = sf.getCriteriaBuilder();

        CriteriaQuery<Sweets> cq = cb.createQuery(Sweets.class);

        Root<Sweets> root = cq.from(Sweets.class);
         
//        Predicate condition = cb.equal(root.get("name"), "mysoorpak");

//        cq.select(root)args.orderBy(cb.asc(root).get("price"));
        cq.orderBy(cb.asc(root.get("price")));

        List<Sweets> s = session.createSelectionQuery(cq).getResultList();

        for (Sweets sweet : s) {
            System.out.println(sweet);
        }

       

        session.close();
        sf.close();
    }
}