package com.library;

public class CheckSetup {

    public static void main(String[] args) {

        HibernateUtil.getSessionFactory();

        System.out.println("Hibernate Setup Successful!");

        HibernateUtil.shutdown();
    }
}