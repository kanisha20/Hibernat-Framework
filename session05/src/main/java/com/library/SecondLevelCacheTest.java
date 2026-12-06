package com.library;

import com.library.entity.Book;
import com.library.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class SecondLevelCacheTest {
    public static void main(String[] args) {
        Long bookId = HibernateUtil.bookIdFromArgs(args);
        // Book is marked @Cacheable and @Cache(READ_WRITE).
        try (SessionFactory factory = HibernateUtil.buildSessionFactory(true, true)) {
            try (Session firstSession = factory.openSession()) {
                var tx = firstSession.beginTransaction();
                Book first = firstSession.get(Book.class, bookId);
                System.out.println("First Session loaded: " + first);
                tx.commit();
            }

            try (Session secondSession = factory.openSession()) {
                var tx = secondSession.beginTransaction();
                Book second = secondSession.get(Book.class, bookId);
                System.out.println("Second Session loaded: " + second);
                tx.commit();
            }
        }
    }
}
