package com.ms.lab9;

public class Account {
	
	private String accountNumber;
	private double balance;
	
	public Account(String accountNumber, double initialBalance) {
		this.accountNumber = accountNumber;
		this.balance = initialBalance;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public synchronized void deposit(double amount) {
		if (amount <= 0)
			throw new IllegalArgumentException("Deposit amount must be positive.");

		balance += amount;
		System.out.println("Deposited " + amount + " to account " + accountNumber + ". New balance: " + balance);
	}
	
	public synchronized void withdraw(double amount) {
		if (amount <= 0)
			throw new IllegalArgumentException("Withdrawal amount must be positive.");
		
		if (amount > balance)
			throw new IllegalArgumentException("Insufficient funds for withdrawal.");

		balance -= amount;
		System.out.println("Withdrew " + amount + " from account " + accountNumber + ". New balance: " + balance);
	}
	
	public synchronized double getBalance() {
		return balance;
	}
}
