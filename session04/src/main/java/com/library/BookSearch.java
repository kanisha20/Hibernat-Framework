package com.library;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class BookSearch {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter minimum price: ");
            BigDecimal minimum = scanner.nextBigDecimal();
            System.out.print("Enter maximum price: ");
            BigDecimal maximum = scanner.nextBigDecimal();

            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                CriteriaBuilder builder = session.getCriteriaBuilder();
                CriteriaQuery<Book> criteria = builder.createQuery(Book.class);
                Root<Book> root = criteria.from(Book.class);

                Predicate fiction = builder.equal(root.get("category"), "Fiction");
                Predicate priceRange = builder.between(root.get("price"), minimum, maximum);
                criteria.select(root).where(builder.and(fiction, priceRange))
                        .orderBy(builder.asc(root.get("price")));

                List<Book> books = session.createQuery(criteria).getResultList();
                if (books.isEmpty()) {
                    System.out.println("No books found.");
                } else {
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
