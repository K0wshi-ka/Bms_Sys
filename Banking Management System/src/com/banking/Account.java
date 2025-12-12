package com.banking;
public abstract class Account {
	private String number;
	private Customer customer;
	private double balance;
	public Account(String number, Customer customer, double balance) {
		super();
		this.number = number;
		this.customer = customer;
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Account [number=" + number + ", customer=" + customer + ", balance=" + balance + "]";
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Amount Deposited Successfully.....!");
	}
	public abstract void withdraw(double amount);
}
