package com.library;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class AddBooks {

    public static void main(String[] args) {

        SessionFactory factory =
                HibernateUtil.getSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Book b1 = new Book(101, "Java Basics", "James", 250);
        Book b2 = new Book(102, "Python Guide", "John", 350);
        Book b3 = new Book(103, "Hibernate", "Martin", 500);
        Book b4 = new Book(104, "C Programming", "Dennis", 150);
        Book b5 = new Book(105, "Web Development", "Robert", 650);
        Book b6 = new Book(106, "Data Structures", "Mark", 800);

        session.persist(b1);
        session.persist(b2);
        session.persist(b3);
        session.persist(b4);
        session.persist(b5);
        session.persist(b6);

        tx.commit();

        session.close();

        System.out.println("6 Books Added Successfully!");

        HibernateUtil.shutdown();
    }
}