package com.codegnan;

public class BankAccount {
	long acoountnumber;
	String accountholder;
	String accounttype;
	double balance;
	
	public void display(double amount)
	{
		if(amount>0)
		{
			balance+=amount; //balance=balance+amount
			System.out.println("Deposited Rs:"+ amount);
		}
		else {
			System.out.println("Error:Deposite amount is must greater than 0");
		}
	}
	public void withdraw(double amount)
	{
		if(amount<=0)
		{
			System.out.println("Error: Withdrawl amount must be positive");
		}
		else {
			if(amount>balance)
			{
				System.out.println("Error: insufficient Funds");
			}
			else {
				balance-=amount;
				//balance =balance-amount
			}
		}
		
		
	}
  
}