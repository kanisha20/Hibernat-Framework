package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class LoanDemo {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // AddMembers.java should be run first. Member ID 1 is used here.
            Member member = session.get(Member.class, 1);
            if (member == null) {
                throw new RuntimeException("Member ID 1 not found. Run AddMembers.java first.");
            }

            // Get three different existing books in the same Session/Transaction.
            List<Book> books = session.createQuery(
                    "from Book order by bookId", Book.class).setMaxResults(3).list();

            if (books.size() < 3) {
                throw new RuntimeException("At least 3 books are required. Run LibrarySeeder.java first.");
            }

            for (Book book : books) {
                Loan loan = new Loan(5, false, member, book);
                loan.setMember(member);
                loan.setBook(book);
                session.persist(loan);
            }

            transaction.commit();
            System.out.println("3 loans saved for " + member.getFullName());

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
