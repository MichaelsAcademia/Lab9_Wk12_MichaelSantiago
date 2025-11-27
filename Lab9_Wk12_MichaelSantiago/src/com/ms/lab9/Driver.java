package com.ms.lab9;

import java.util.HashSet;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		
		// Using HashSet to store unique accounts
		HashSet<Account> accounts = new HashSet<>();
		
		Scanner sc = new Scanner(System.in);
		
		int choice;
		do {
			AccountMenu();
			
			choice = sc.nextInt();
			sc.nextLine();
			
			switch (choice) {
				case 1:
					// List Accounts
					
					if (accounts.isEmpty()) {
						System.out.println("No accounts available.");
						break;
					}
					
					for (Account acc : accounts) {
						System.out.println("Account Number: " + acc.getAccountNumber() + ", Balance: " + acc.getBalance());
					}
					break;
					
				case 2:
					// Select Account
					System.out.print("Enter Account Number to Select: ");
					String accNum = sc.nextLine();
					
					Account selectedAccount = null;
					
					for (Account acc : accounts) {
						if (acc.getAccountNumber().equals(accNum)) {
							selectedAccount = acc;
							break;
						}
					}
					
					if (selectedAccount == null) {
						System.out.println("Account not found.");
						break;
					}
					
					int accChoice;
					do {
						AccountSubMenu();
						
						accChoice = sc.nextInt();
						sc.nextLine();
						
						switch (accChoice) {
							case 1:
								// Deposit
								System.out.print("Enter amount to deposit: ");
								double depAmount = sc.nextDouble();
								sc.nextLine();
								try {
									selectedAccount.deposit(depAmount);
								} catch (IllegalArgumentException e) {
									System.out.println(e.getMessage());
								}
								
								break;
								
							case 2:
								// Withdraw
								System.out.print("Enter amount to withdraw: ");
								double withAmount = sc.nextDouble();
								sc.nextLine();
								try {
									selectedAccount.withdraw(withAmount);
								} catch (IllegalArgumentException e) {
									System.out.println(e.getMessage());
								}
								
								break;
								
							case 3:
								// Check Balance
								System.out.println("Current Balance: " + selectedAccount.getBalance());
								
								break;
								
							case 4:
								// Back to Main Menu
								System.out.println("Returning to Main Menu...");
								
								break;
								
						}
					} while (accChoice != 4);
					
					break;
					
				case 3:
					// Create Account
					System.out.print("Enter New Account Number: ");
					String newAccNum = sc.nextLine();
					
					// Check for duplicate account number
					for (Account acc : accounts) {
						if (acc.getAccountNumber().equals(newAccNum)) {
							System.out.println("Account number already exists.");
							newAccNum = null;
							break;
						}
					}
					
					if (newAccNum == null)
						break;
					
					System.out.print("Enter Initial Balance: ");
					double initialBalance = sc.nextDouble();
					sc.nextLine();
					accounts.add(new Account(newAccNum, initialBalance));
					System.out.println("Account " + newAccNum + " created with balance " + initialBalance);
					
					break;
					
				case 4:
					// 5 Deposits and  3 Withdrawals Test
					
					System.out.println("Creating an Account for Test");
					Account testAccount = new Account("TEST123", 1000);
					
					System.out.println("Created Account TEST123 with Initial Balance 1000");
					
					System.out.println("Starting Test with 5 Deposits and 3 Withdrawals");
					
					System.out.println("Starting Depits:");
					
					try {
						testAccount.deposit(-50); // should fail
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					
					try {
						testAccount.deposit(0); // should fail
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					
					testAccount.deposit(300);
					testAccount.deposit(400);
					testAccount.deposit(600);
					
					System.out.println("Starting Withdrawals:");
					
					try {
						testAccount.withdraw(-100); // should fail
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					try {
						testAccount.withdraw(10000); // should fail
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					
					testAccount.withdraw(200);
					testAccount.withdraw(100);
					
					System.out.println("Test Completed.");
					System.out.println("Final Balance after Test: " + testAccount.getBalance());
				
				case 5:
					System.out.println("Exiting...");
					
					break;
			}
		} while (choice != 5);
		
		sc.close();

	}
	
	public static void AccountMenu() {
		System.out.println("\n======= Account Menu =======");
		System.out.println("1. List Accounts");
		System.out.println("2. Select Account");
		System.out.println("3. Create Account");
		System.out.println("4. Run Deposit/Withdrawal Test");
		System.out.println("5. Exit");
		System.out.print("Enter choice: ");
	}
	
	public static void AccountSubMenu() {
		System.out.println("\n--- Account Operations ---");
		System.out.println("1. Deposit");
		System.out.println("2. Withdraw");
		System.out.println("3. Check Balance");
		System.out.println("4. Back to Main Menu");
		System.out.print("Enter choice: ");
	}

}
