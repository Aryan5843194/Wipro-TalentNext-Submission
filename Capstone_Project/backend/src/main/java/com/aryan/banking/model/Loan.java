package com.aryan.banking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    /** HOME, EDUCATION, PERSONAL, VEHICLE */
    private String loanType;

    private double principal;
    private double interestRate;   // annual percentage, e.g. 9.0 means 9%
    private int tenureMonths;
    private double emi;
    private int paidMonths = 0;

    /** ACTIVE or CLOSED */
    private String status = "ACTIVE";

    public Loan() {
    }

    public Loan(Customer customer, String loanType, double principal,
                double interestRate, int tenureMonths, double emi) {
        this.customer = customer;
        this.loanType = loanType;
        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.emi = emi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }
    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }
    public double getEmi() { return emi; }
    public void setEmi(double emi) { this.emi = emi; }
    public int getPaidMonths() { return paidMonths; }
    public void setPaidMonths(int paidMonths) { this.paidMonths = paidMonths; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
