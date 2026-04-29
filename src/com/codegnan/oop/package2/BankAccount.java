package com.codegnan.oop.package2;

public class BankAccount {
    private double balance;
    
    public BankAccount(double balance) {
    	    this.balance = balance;
    }
    
    public void withdraw(double amount) throws InsufficientBalanceException {
    	
    	//only using if condition
    	if (amount > balance) {
    		throw new InsufficientBalanceException("Invalid balance");   	
    }
    	
    	balance = balance - amount;
    	System.out.println("Withdrawal successful. Remaining balance: " +balance);
}
}
