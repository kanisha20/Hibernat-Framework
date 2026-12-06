package com.library;

public class CheckSetup {

    public static void main(String[] args) {
        try {
            HibernateUtil.getSessionFactory();
            System.out.println("Hibernate setup successful. Check library_db for books and members tables.");
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
