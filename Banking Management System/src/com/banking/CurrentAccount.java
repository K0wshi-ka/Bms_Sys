package com.banking;
public class CurrentAccount extends Account {
	private static final double OVER_DRAFT_LIMIT = -10000.00;
	public CurrentAccount(String number, Customer customer, double balance) {
		super(number, customer, balance);
	}

	@Override
	public void withdraw(double amount) {
		if(getBalance() - amount >= OVER_DRAFT_LIMIT ) {
			setBalance(getBalance() - amount);
			System.out.println("Amount Withdraw Successfully...!");
		}
		else {
			System.out.println("Over Draft Limit Exceeded....!");
		}
	}

}
