package com.library;

import org.hibernate.Session;
import java.util.List;

public class LoanReport {

    public static void main(String[] args) {
        int memberId = 1;

        if (args.length > 0) {
            try {
                memberId = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Please provide a valid numeric member ID.");
                return;
            }
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Member and lazy loans are read while this Session remains open.
            Member member = session.get(Member.class, memberId);

            if (member == null) {
                System.out.println("Member not found: " + memberId);
                return;
            }

            List<Loan> loans = member.getLoans();

            System.out.println("Member Name: " + member.getFullName());
            System.out.println("Number of Loans: " + loans.size());

            if (loans.isEmpty()) {
                System.out.println("No loans");
            } else {
                for (Loan loan : loans) {
                    // Loan.book is also LAZY, so read its title before Session closes.
                    System.out.println("Borrowed Book: " + loan.getBook().getTitle());
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
