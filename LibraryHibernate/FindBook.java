package com.library;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class FindBook {

    public static void main(String[] args) {

        SessionFactory factory =
                HibernateUtil.getSessionFactory();

        Session session = factory.openSession();

        int id = 103;

        Book book = session.find(Book.class, id);

        if (book != null) {

            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Price: " + book.getPrice());

        } else {

            System.out.println("Book not found");
        }

        session.close();

        HibernateUtil.shutdown();
    }
}