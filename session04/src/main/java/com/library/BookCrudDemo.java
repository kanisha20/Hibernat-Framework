package com.library;

import java.math.BigDecimal;

public class BookCrudDemo {
    public static void main(String[] args) {
        BookCrud crud = new BookCrud();

        try {
            Long id = crud.create(new Book("Test Book", "Fiction", new BigDecimal("300.00")));
            System.out.println("Created: " + crud.read(id));

            crud.raisePrice(id, new BigDecimal("10"));
            System.out.println("After 10% price increase: " + crud.read(id));

            crud.delete(id);
            Book deletedBook = crud.read(id);
            if (deletedBook == null) {
                System.out.println("Deleted");
            } else {
                System.out.println("Book still exists: " + deletedBook);
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
