package com.library;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private Integer loanId;

    @Column(name = "days_kept")
    private int daysKept;

    @Column(name = "returned")
    private boolean returned;

    // Loan owns this relationship and stores the member_id foreign key.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    // Each loan refers to one book and stores the book_id foreign key.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;

    public Loan() {
    }

    public Loan(int daysKept, boolean returned, Member member, Book book) {
        this.daysKept = daysKept;
        this.returned = returned;
        this.member = member;
        this.book = book;
    }

    public Integer getLoanId() {
        return loanId;
    }

    public int getDaysKept() {
        return daysKept;
    }

    public void setDaysKept(int daysKept) {
        this.daysKept = daysKept;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
