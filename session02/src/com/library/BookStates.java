package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class BookStates {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // A new object is TRANSIENT because it is not saved in the database.
            Book book = new Book(
                    "Learning Hibernate",
                    "Rahul Sharma",
                    "BK-STATE",
                    "Technology",
                    450.00
            );

            System.out.println("TRANSIENT id=" + book.getBookId()
                    + " inSession=" + session.contains(book));

            // persist() makes the object persistent in this Session.
            session.persist(book);

            System.out.println("PERSISTENT id=" + book.getBookId()
                    + " inSession=" + session.contains(book));

            // Hibernate tracks this change. No second save/update call is needed.
            book.setPrice(550.00);

            transaction.commit();
            System.out.println("Book saved. Updated price = " + book.getPrice());

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
