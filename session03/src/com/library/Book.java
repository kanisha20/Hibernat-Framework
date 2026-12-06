package com.library;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Integer bookId;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "author_name", length = 80)
    private String authorName;

    @Column(name = "book_code", unique = true, length = 10)
    private String bookCode;

    @Column(name = "category", length = 30)
    private String category;

    @Column(name = "price")
    private double price;

    @ManyToMany(mappedBy = "wishlist")
    private Set<Member> wishedByMembers;

    public Book() {
    }

    public Book(String title, String authorName, String bookCode,
                String category, double price) {
        this.title = title;
        this.authorName = authorName;
        this.bookCode = bookCode;
        this.category = category;
        this.price = price;
    }

    public Integer getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getBookCode() {
        return bookCode;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
