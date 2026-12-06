package com.library;

import com.library.entity.Book;
import com.library.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class FirstLevelCacheTest {
    public static void main(String[] args) {
        Long bookId = HibernateUtil.bookIdFromArgs(args);
        // Second-level cache is OFF: this test demonstrates only the Session-level cache.
        try (SessionFactory factory = HibernateUtil.buildSessionFactory(false, true)) {
            Book first;
            Book second;
            try (Session session = factory.openSession()) {
                var tx = session.beginTransaction();
                first = session.get(Book.class, bookId);
                second = session.get(Book.class, bookId);
                System.out.println("Same object inside first Session (==): " + (first == second));
                tx.commit();
            }

            try (Session secondSession = factory.openSession()) {
                var tx = secondSession.beginTransaction();
                Book third = secondSession.get(Book.class, bookId);
                System.out.println("Second Session returns same object as first Session (==): "
                        + (first == third));
                tx.commit();
            }
        }
    }
}
