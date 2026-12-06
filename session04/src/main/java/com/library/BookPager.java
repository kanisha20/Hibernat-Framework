package com.library;

import org.hibernate.Session;
import java.util.List;
import java.util.Scanner;

public class BookPager {
    private static final int PAGE_SIZE = 4;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter page number (starting from 1): ");
            int page = scanner.nextInt();

            if (page < 1) {
                System.out.println("Please enter a page number of 1 or greater.");
                return;
            }

            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                int firstResult = (page - 1) * PAGE_SIZE;
                List<Book> books = session.createQuery(
                                "FROM Book b ORDER BY b.title", Book.class)
                        .setFirstResult(firstResult)
                        .setMaxResults(PAGE_SIZE)
                        .getResultList();

                if (books.isEmpty()) {
                    System.out.println("No more books.");
                } else {
                    System.out.println("Page " + page + ":");
                    books.forEach(System.out::println);
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
