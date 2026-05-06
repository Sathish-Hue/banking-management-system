package com.bank;
public class Account {

    private int accountId;
    private String accountNumber;
    private String holderName;
    private String accountType;
    private double balance;

    public Account(int accountId, String accountNumber, String holderName,
                   String accountType, double balance) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return String.format(
                "| %-10s | %-20s | %-10s | ₹%-10.2f |",
                accountNumber, holderName, accountType, balance
        );
    }
}