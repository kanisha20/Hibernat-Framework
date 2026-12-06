package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loans")
public class Loan {
    @Id
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;

    public Loan() {}
    public Long getId() { return id; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public void setId(Long id) { this.id = id; }
    public void setMember(Member member) { this.member = member; }
    public void setBook(Book book) { this.book = book; }
}
