package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class WishlistDemo {

    public static void main(String[] args) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // AddMembers.java and LibrarySeeder.java should be run first.
            Member firstMember = session.get(Member.class, 1);
            Member secondMember = session.get(Member.class, 2);

            if (firstMember == null || secondMember == null) {
                throw new RuntimeException("Members 1 and 2 not found. Run AddMembers.java first.");
            }

            List<Book> books = session.createQuery(
                    "from Book order by bookId", Book.class).setMaxResults(3).list();

            if (books.size() < 3) {
                throw new RuntimeException("At least 3 books are required. Run LibrarySeeder.java first.");
            }

            // First member gets 3 books.
            firstMember.getWishlist().add(books.get(0));
            firstMember.getWishlist().add(books.get(1));
            firstMember.getWishlist().add(books.get(2));

            // Second member gets 2 books. Total join-table rows = 5.
            secondMember.getWishlist().add(books.get(0));
            secondMember.getWishlist().add(books.get(1));

            // Both members are managed. Hibernate saves the join rows at commit.
            transaction.commit();
            System.out.println("Wishlist saved. First member: 3 books, second member: 2 books.");

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
