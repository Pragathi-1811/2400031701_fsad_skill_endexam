package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        App p = new App();
        p.setName("Library Management System");
        p.setDescription("Hibernate Maven Project");
       

        session.save(p);
        tx.commit();

        System.out.println("Inserted ID: " + p.getId());

        App pr = session.get(App.class, p.getId());

        System.out.println("ID: " + pr.getId());
        System.out.println("Name: " + pr.getName());
        System.out.println("Description: " + pr.getDescription());
        System.out.println("Date: " + pr.getDate());
        System.out.println("Status: " + pr.getStatus());

        session.close();
        sf.close();
    }
}