package com.library;

import org.hibernate.Session;
import java.util.List;
import java.util.Scanner;

public class BookQueries {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter book category: ");
            String category = scanner.nextLine().trim();

            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                // Named parameter binding prevents query-string concatenation.
                List<Book> books = session.createQuery(
                                "FROM Book b WHERE b.category = :cat ORDER BY b.price DESC",
                                Book.class)
                        .setParameter("cat", category)
                        .getResultList();

                if (books.isEmpty()) {
                    System.out.println("No books found.");
                } else {
                    System.out.println("Books in " + category + " (price high to low):");
                    for (Book book : books) {
                        System.out.println(book.getTitle() + " - ₹" + book.getPrice());
                    }
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
