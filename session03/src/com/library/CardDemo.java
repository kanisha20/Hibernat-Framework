package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class CardDemo {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Member member = new Member("Neha Shah", "Ahmedabad", 2026);
            LibraryCard card = new LibraryCard("LC-001", 2030);
            member.setLibraryCard(card);

            // Only Member is persisted. CascadeType.ALL saves the card too.
            session.persist(member);

            transaction.commit();
            System.out.println("Member and library card saved successfully.");
            System.out.println("Member ID: " + member.getMemberId());
            System.out.println("Card Number: " + card.getCardNumber());

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
