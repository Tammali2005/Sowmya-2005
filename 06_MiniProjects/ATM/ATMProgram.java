import java.util.Scanner;

class ATMProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int choice;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    int deposit = sc.nextInt();
                    balance += deposit;
                    System.out.println("Money deposited successfully.");
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    int withdraw = sc.nextInt();
                    if (withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Please collect your cash.");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}


# ATM Program (Java Mini Project)

This is a simple console-based ATM application written in Java.

## Features
- Check account balance
- Deposit money
- Withdraw money
- Menu-driven program

## Concepts Used
- Scanner class
- Switch case
- Loops
- Conditional statements

Author: SS
