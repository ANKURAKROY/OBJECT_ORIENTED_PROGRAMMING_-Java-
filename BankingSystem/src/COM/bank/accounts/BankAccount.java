package com.bank.accounts;

import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;

public class BankAccount {

    
    private double balance;
    protected String accountHolderName;
    private String accountType;
    private String accountNumber;

  
    public BankAccount(String accountHolderName, String accountNumber,
                       String accountType, double balance) {

        if (balance <= 0) {
            throw new InvalidAmountException(
                "Initial balance must be greater than zero."
            );
        }

        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Deposit amount must be greater than zero."
            );
        }

        balance = balance + amount;

        AuditLogger.log(
            "Deposit of Rs. " + amount + " completed successfully."
        );
    }

  
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds! Available balance: Rs. " + balance
            );
        }

        balance = balance - amount;

        AuditLogger.log(
            "Withdrawal of Rs. " + amount + " completed successfully."
        );
    }

  
    public double getBalance() {
        return balance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }
}
