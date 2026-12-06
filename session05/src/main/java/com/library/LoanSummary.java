package com.library;

import com.library.entity.Book;
import com.library.entity.Loan;
import com.library.entity.Member;
import com.library.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

public class LoanSummary {
    public static void main(String[] args) {
        try (SessionFactory factory = HibernateUtil.buildSessionFactory(false, true);
             Session session = factory.openSession()) {

            Statistics statistics = factory.getStatistics();
            statistics.clear(); // Must be immediately before the one HQL query.

            var members = session.createQuery(
                    "select distinct m from Member m " +
                    "left join fetch m.loans l " +
                    "left join fetch l.book",
                    Member.class
            ).getResultList();

            for (Member member : members) {
                System.out.println("Member: " + member.getName());
                if (member.getLoans().isEmpty()) {
                    System.out.println("  No loans");
                } else {
                    for (Loan loan : member.getLoans()) {
                        Book book = loan.getBook();
                        System.out.println("  - " + (book == null ? "(no book)" : book.getTitle()));
                    }
                }
            }

            System.out.println("Prepared statement count: "
                    + statistics.getPrepareStatementCount());
        }
    }
}
