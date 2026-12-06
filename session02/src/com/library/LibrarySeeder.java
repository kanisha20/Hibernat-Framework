package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class LibrarySeeder {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Run this class only once. book_code values must remain unique.
            session.persist(new Book("The Silent Patient", "Alex Michaelides", "BK-001", "Fiction", 450.00));
            session.persist(new Book("Wings of Fire", "A. P. J. Abdul Kalam", "BK-002", "Biography", 300.00));
            session.persist(new Book("A Brief History of Time", "Stephen Hawking", "BK-003", "Science", 650.00));
            session.persist(new Book("The Alchemist", "Paulo Coelho", "BK-004", "Fiction", 280.00));
            session.persist(new Book("Basic Chemistry", "R. K. Gupta", "BK-005", "Science", 520.00));
            session.persist(new Book("Indian Cooking", "Sanjeev Kapoor", "BK-006", "Cooking", 750.00));
            session.persist(new Book("Java Made Easy", "James Gosling", "BK-007", "Technology", 890.00));
            session.persist(new Book("The Secret Garden", "Frances Hodgson", "BK-008", "Fiction", 220.00));
            session.persist(new Book("Everyday Recipes", "Nita Mehta", "BK-009", "Cooking", 400.00));
            session.persist(new Book("Science Around Us", "Anil Kumar", "BK-010", "Science", 600.00));

            transaction.commit();
            System.out.println("10 books inserted successfully.");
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
