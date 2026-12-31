package com.aryan.banking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    /** Only the masked number is stored, e.g. **** **** **** 4821 */
    private String maskedNumber;

    /** DEBIT or CREDIT */
    private String cardType;

    private double cardLimit;
    private double usedAmount;
    private boolean frozen = false;
    private String expiryDate;

    public Card() {
    }

    public Card(Customer customer, String maskedNumber, String cardType,
                double cardLimit, double usedAmount, String expiryDate) {
        this.customer = customer;
        this.maskedNumber = maskedNumber;
        this.cardType = cardType;
        this.cardLimit = cardLimit;
        this.usedAmount = usedAmount;
        this.expiryDate = expiryDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getMaskedNumber() { return maskedNumber; }
    public void setMaskedNumber(String maskedNumber) { this.maskedNumber = maskedNumber; }
    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public double getCardLimit() { return cardLimit; }
    public void setCardLimit(double cardLimit) { this.cardLimit = cardLimit; }
    public double getUsedAmount() { return usedAmount; }
    public void setUsedAmount(double usedAmount) { this.usedAmount = usedAmount; }
    public boolean isFrozen() { return frozen; }
    public void setFrozen(boolean frozen) { this.frozen = frozen; }
    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}
