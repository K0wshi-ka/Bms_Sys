package com.banking;
public class SavingsAccount extends Account{
	private static final double MINIMUM_BALANCE = 1000.00;
	public SavingsAccount(String number, Customer customer, double balance) {
		super(number, customer, balance);
	}

	@Override
	public void withdraw(double amount) {
		if(getBalance() - amount >= MINIMUM_BALANCE ) {
			setBalance(getBalance() - amount);
			System.out.println("Amount Withdraw Successfully...!");
		}
		else {
			System.out.println("Insufficient Funds");
		}
	}

}
