package com.meera.classes;
class RBI 
{
    protected double minInterestRate = 4.0;
    protected double minBalance = 1000.0;
    protected double maxWithdrawalLimit = 50000.0;

    public void displayGuidelines() {
        System.out.println("RBI Guidelines:");
        System.out.println("Minimum Interest Rate: " + minInterestRate + "%");
        System.out.println("Minimum Balance: " + minBalance);
        System.out.println("Maximum Withdrawal Limit: " + maxWithdrawalLimit);
    }

    public double getInterestRate() {
        return minInterestRate;
    }
}

class SBI extends RBI {
    @Override
    public double getInterestRate() {
        return 5.0; // SBI has a higher interest rate
    }
}

class ICICI extends RBI {
    @Override
    public double getInterestRate() {
        return 4.5; // ICICI has a slightly higher interest rate
    }
}

class PNB extends RBI {
    @Override
    public double getInterestRate() {
        return 4.2; // PNB has a slightly higher interest rate
    }
}

class Account {
    private int accNo;
    private String accHolderName;
    private double balance;

    public Account(int accNo, String accHolderName, double balance) {
        this.accNo = accNo;
        this.accHolderName = accHolderName;
        this.balance = balance;
        System.out.println("Account created successfully.");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully. New balance: " + balance);
        } else {
            System.out.println("Invalid amount. Please try again.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully. New balance: " + balance);
        } else {
            System.out.println("Invalid amount or insufficient balance. Please try again.");
        }
    }

    public void printAccountDetails() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Holder: " + accHolderName);
        System.out.println("Balance: " + balance);
    }
}

class Customer1{
    private String name;
    private Account account;

    public Customer1(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public void performBanking(RBI bank) {
        bank.displayGuidelines();
        System.out.println("Interest Rate: " + bank.getInterestRate() + "%");
        account.printAccountDetails();
    }
}

 public class Bank2{
    public static void main(String[] args) {
        // Create an account with hardcoded values
        Account account = new Account(123456, "Alice", 5000.0);
        Customer1 customer = new Customer1("Alice", account);

        // Perform banking operations using different banks
        RBI sbi = new SBI();
        System.out.println("\nUsing SBI guidelines:");
        customer.performBanking(sbi);
        RBI icici= new SBI();
        System.out.println("\nUsing ICICI guidelines:");
        customer.performBanking(icici);

        RBI pnb = new PNB();
        System.out.println("\nUsing PNB guidelines:");
        customer.performBanking(pnb);
    }
}
