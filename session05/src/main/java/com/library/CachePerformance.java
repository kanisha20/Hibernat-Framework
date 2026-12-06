package com.library;

import com.library.entity.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import com.library.util.HibernateUtil;

import java.util.List;

public class CachePerformance {
    private static final int ROUNDS = 50;

    private static void run(boolean cacheEnabled) {
        try (SessionFactory factory = HibernateUtil.buildSessionFactory(cacheEnabled, false)) {
            // Fetch all IDs with one HQL query before timing the entity loads.
            List<Long> ids;
            try (Session session = factory.openSession()) {
                ids = session.createQuery("select b.id from Book b order by b.id", Long.class)
                        .getResultList();
            }

            Statistics statistics = factory.getStatistics();
            statistics.clear();
            long start = System.nanoTime();

            // Each individual Book load is done in a fresh Session.
            for (int round = 0; round < ROUNDS; round++) {
                for (Long id : ids) {
                    try (Session session = factory.openSession()) {
                        var tx = session.beginTransaction();
                        session.get(Book.class, id);
                        tx.commit();
                    }
                }
            }

            long elapsedNanos = System.nanoTime() - start;
            System.out.println("Second-level cache: " + (cacheEnabled ? "ON" : "OFF"));
            System.out.printf("Total loading time: %.3f ms%n", elapsedNanos / 1_000_000.0);
            System.out.println("Second-level cache hit count: "
                    + statistics.getSecondLevelCacheHitCount());
            System.out.println("Books: " + ids.size() + ", rounds: " + ROUNDS);
            System.out.println("----------------------------------------");
        }
    }

    public static void main(String[] args) {
        run(false);
        run(true);
    }
}
