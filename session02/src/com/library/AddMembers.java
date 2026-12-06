package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class AddMembers {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.persist(new Member("Aarav Shah", "Ahmedabad", 2022));
            session.persist(new Member("Priya Patel", "Surat", 2023));
            session.persist(new Member("Rohan Mehta", "Vadodara", 2021));
            session.persist(new Member("Ananya Joshi", "Jaipur", 2024));
            session.persist(new Member("Kabir Desai", "Mumbai", 2022));

            transaction.commit();
            System.out.println("5 members inserted successfully.");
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
