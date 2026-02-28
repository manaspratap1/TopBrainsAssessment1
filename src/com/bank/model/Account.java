package com.bank.model;

public class Account {

    private String accountNumber;
    private double balance;
    private boolean isActive;

    public Account(String accountNumber, double balance, boolean isActive) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.isActive = isActive;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}