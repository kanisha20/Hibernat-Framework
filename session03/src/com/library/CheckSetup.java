package com.library;

public class CheckSetup {

    public static void main(String[] args) {
        try {
            HibernateUtil.getSessionFactory();
            System.out.println("Hibernate setup successful. Tables are ready.");
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
