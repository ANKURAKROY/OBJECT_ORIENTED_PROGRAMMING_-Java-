package com.bank.main;

import java.util.Scanner;

import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SavingsAccount account = null;

        try {

            // Account creation
            System.out.println("===== BANKING MANAGEMENT SYSTEM =====");

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Number: ");
            String accountNumber = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = Double.parseDouble(sc.nextLine());

            account = new SavingsAccount(name, accountNumber, balance);

            System.out.println("\nAccount Created Successfully!");

            // Main menu
            int choice;

            do {

                System.out.println("\n========== BANK MENU ==========");
                System.out.println("1. Display Account Details");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Check Balance");
                System.out.println("5. Modify Account Holder Name");
                System.out.println("6. Modify Account Number");
                System.out.println("7. Exit");

                System.out.print("\nEnter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        account.displayAccountDetails();
                        break;

                    case 2:

                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount =
                            Double.parseDouble(sc.nextLine());

                        account.deposit(depositAmount);

                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance: Rs. "
                                           + account.getBalance());
                        break;

                    case 3:

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdrawAmount =
                            Double.parseDouble(sc.nextLine());

                        account.withdraw(withdrawAmount);

                        System.out.println("Withdrawal Successful!");
                        System.out.println("Updated Balance: Rs. "
                                           + account.getBalance());
                        break;

                    case 4:

                        System.out.println("Current Balance: Rs. "
                                           + account.getBalance());
                        break;

                    case 5:

                        System.out.print("Enter New Account Holder Name: ");
                        String newName = sc.nextLine();

                        account.setAccountHolderName(newName);

                        System.out.println("Account Holder Name Updated!");
                        break;

                    case 6:

                        System.out.print("Enter New Account Number: ");
                        String newNumber = sc.nextLine();

                        account.setAccountNumber(newNumber);

                        System.out.println("Account Number Updated!");
                        break;

                    case 7:

                        System.out.println("Thank You for Using Our Banking System!");
                        break;

                    default:

                        System.out.println("Invalid Choice! Please Try Again.");

                }

            } while (choice != 7);

        }

        catch (InsufficientFundsException e) {

            System.out.println("Transaction Failed: " + e.getMessage());

        }

        catch (InvalidAmountException e) {

            System.out.println("Invalid Amount: " + e.getMessage());

        }

        catch (NumberFormatException e) {

            System.out.println("Invalid Input! Please Enter Numeric Values.");

        }

        finally {

            System.out.println("\n===== PROGRAM TERMINATED =====");
            sc.close();

        }
    }
}
