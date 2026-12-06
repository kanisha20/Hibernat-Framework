package com.library;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "library_cards")
public class LibraryCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "card_id")
    private Integer cardId;

    @Column(name = "card_number", unique = true, nullable = false, length = 20)
    private String cardNumber;

    @Column(name = "valid_till_year")
    private int validTillYear;

    public LibraryCard() {
    }

    public LibraryCard(String cardNumber, int validTillYear) {
        this.cardNumber = cardNumber;
        this.validTillYear = validTillYear;
    }

    public Integer getCardId() {
        return cardId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public int getValidTillYear() {
        return validTillYear;
    }

    public void setValidTillYear(int validTillYear) {
        this.validTillYear = validTillYear;
    }
}
