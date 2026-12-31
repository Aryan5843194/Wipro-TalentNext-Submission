package com.aryan.banking.dto;

public record EmiResponse(double principal, double interestRate, int tenureMonths,
                          double emi, double totalPayable, double totalInterest) {
}
