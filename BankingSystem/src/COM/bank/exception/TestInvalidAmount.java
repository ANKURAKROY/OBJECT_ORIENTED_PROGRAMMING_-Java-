package com.bank.exception;

public class TestInvalidAmount {

    public static void main(String[] args) {

        try {
            double amount = -500;

            if (amount <= 0) {
                throw new InvalidAmountException(
                    "Invalid amount! Amount must be greater than zero."
                );
            }

            System.out.println("Valid amount: " + amount);
        }

        catch (InvalidAmountException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program executed successfully.");
    }
}
