package com.meera.classes;

class AccountDetails{
	int Accno;
	String name;
	int Phone_No;
	float balance_amt;

	void createAccount(int AccountNo,String name,int Phone_No,float balanceamt) 
		{
		this.Accno=AccountNo;
		this.name=name;
		this.Phone_No=Phone_No;
		this.balance_amt=balanceamt;
	
		System.out.println("details of account are: ");
		System.out.println(AccountNo);
		System.out.println(name);
		System.out.println(Phone_No);
		System.out.println(balanceamt);
		System.out.println("account created successfully!");
		}
	void deposit(float depositamt) {
		if(depositamt>0) {
		
		balance_amt=balance_amt+depositamt;
		}
		else {
			System.out.println("error:please enter valid deposit amount ");
		}
		
		System.out.println("amount deposited is "+ depositamt);
		
	}
	void withdraw(float withdrawamt) {
		if(withdrawamt>balance_amt ) {
			System.out.println("error:enter valid amount");
		}
		else if(withdrawamt<balance_amt && withdrawamt>0 ) 
		{
			balance_amt-=withdrawamt;
		}
		else {
			System.out.println("error:enter positive amount");
		}
		System.out.println("amount withdrawn is "+withdrawamt);
		
	}
	void PrintAccount() 
	{
	
	System.out.println("after updation the account details are:");
	System.out.println(Accno);
	System.out.println(name);
	System.out.println(Phone_No);
	System.out.println(balance_amt);

	}
}

public class Account 
{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccountDetails obj1 =new AccountDetails();
		obj1.createAccount(1234, "abc",4567, 12000);
		obj1.deposit(1000);
		obj1.PrintAccount();
		obj1.withdraw(500);
		obj1.PrintAccount();
	}
}


