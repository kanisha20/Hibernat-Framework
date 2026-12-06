package com.library;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.math.BigDecimal;

public class BookCrud {
    // CREATE: saves a new book and returns its generated bookId.
    public Long create(Book book) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Long id = (Long) session.save(book);
            tx.commit();
            return id;
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw ex;
        }
    }

    // READ: retrieves one book using its primary key.
    public Book read(Long bookId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Book.class, bookId);
        }
    }

    // UPDATE: changes a managed persistent object; Hibernate saves it at commit.
    public void raisePrice(Long bookId, BigDecimal percentage) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Book book = session.get(Book.class, bookId);
            if (book != null) {
                BigDecimal increase = book.getPrice()
                        .multiply(percentage)
                        .divide(new BigDecimal("100"));
                book.setPrice(book.getPrice().add(increase));
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw ex;
        }
    }

    // DELETE: removes the selected book.
    public void delete(Long bookId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Book book = session.get(Book.class, bookId);
            if (book != null) session.remove(book);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw ex;
        }
    }
}
