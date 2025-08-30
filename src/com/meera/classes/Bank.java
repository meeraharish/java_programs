package com.meera.classes;

class RBI {
    // Defining the minimum interest rate set by RBI
    protected double minInterestRate = 4.0; 

    // Method to get interest rate, which can be overridden by derived classes
    public double getInterestRate() {
        return minInterestRate;
    }

    // Other RBI guidelines can be implemented, like minimum balance, withdrawal limits, etc.
    public double getMinBalance() {
        return 1000.0;
    }

    public double getMaxWithdrawalLimit() {
        return 50000.0;
    }
}

// SBI class: Derived from RBI
class SBI extends RBI {
	/*public SBI(){
		System.out.println("this is sbi");
	}*/
    private double interestRate = 5.5;

    // Overriding getInterestRate method to provide SBI specific interest rate
    @Override
    public double getInterestRate() {
        return interestRate;
    }
}

// ICICI class: Derived from RBI
class ICICI extends RBI {
    private double interestRate = 6.0;

    // Overriding getInterestRate method to provide ICICI specific interest rate
    @Override
    public double getInterestRate() {
        return interestRate;
    }
}

// PNB class: Derived from RBI
class PNB extends RBI {
    private double interestRate = 5.0;

    // Overriding getInterestRate method to provide PNB specific interest rate
    @Override
    public double getInterestRate() {
        return interestRate;
    }
}

// Customer class
class Customer {
    private String name;
    private Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public Account getAccount() {
        return account;
    }
}

// Account class
class Account{
    private RBI bank;

    public Account(RBI bank) {
    	//System.out.println("this is inside account class ");
        this.bank = bank;
    }

    public double getInterestRate() {
        return bank.getInterestRate();
    }

    public double getMinBalance() {
        return bank.getMinBalance();
    }

    public double getMaxWithdrawalLimit() {
        return bank.getMaxWithdrawalLimit();
    }
}

// Main class to demonstrate dynamic polymorphism
public class Bank {
    public static void main(String[] args) {
        // Creating customers with different bank accounts
        Account sbiAccount = new Account(new SBI());
        Customer customer1 = new Customer("Alice", sbiAccount);

        Account iciciAccount = new Account(new ICICI());
        Customer customer2 = new Customer("Bob", iciciAccount);

        Account pnbAccount = new Account(new PNB());
        Customer customer3 = new Customer("Charlie", pnbAccount);

        // Displaying the bank details of each customer
        displayBankDetails(customer1);
        displayBankDetails(customer2);
        displayBankDetails(customer3);
    }

    public static void displayBankDetails(Customer customer) {
        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Interest Rate: " + customer.getAccount().getInterestRate() + "%");
        System.out.println("Minimum Balance: " + customer.getAccount().getMinBalance());
        System.out.println("Maximum Withdrawal Limit: " + customer.getAccount().getMaxWithdrawalLimit());
        System.out.println();
    }
}

