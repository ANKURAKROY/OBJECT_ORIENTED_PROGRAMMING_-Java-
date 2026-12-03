package com.bank.main;

import com.bank.accounts.BankAccount;

public class SavingsAccount extends BankAccount {

    // Constructor
    public SavingsAccount(String accountHolderName,
                          String accountNumber,
                          double openingBalance) {

        super(accountHolderName, accountNumber,
              "Savings", openingBalance);
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("\n--- SAVINGS ACCOUNT DETAILS ---");

        System.out.println("Account Holder : " + accountHolderName);

        System.out.println("Account Number : " + getAccountNumber());

        System.out.println("Account Type   : " + getAccountType());

        System.out.println("Current Balance: Rs. " + getBalance());
    }
}
