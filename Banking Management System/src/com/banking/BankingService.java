package com.banking;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public class BankingService {
	Map<String, Customer> customers = new LinkedHashMap<String, Customer>();
	Map<String, Account> accounts = new LinkedHashMap<String, Account>();
	public void createCustomer(String id, String name) {
		if(customers.containsKey(id)) {
			System.out.println("Customer ID already Exist......!");
		}
		else {
			Customer customer=new  Customer(id, name);
			customers.put(id, customer);
			System.out.println(customer);
			System.out.println("Customer Created Successfully.....!");
			
		}
	}
	public void createAccount(String acc_type, String acc_number, String cust_id, double balance) {
		if(customers.containsKey(cust_id)) {
			if(accounts.containsKey(acc_number)) {
				System.out.println("Account Already Exist...!");
			}
			else {
				Customer customer = customers.get(cust_id);
				if(acc_type.equalsIgnoreCase("Savings")) {
					Account account = new SavingsAccount(acc_number, customer, balance);
					accounts.put(acc_number, account);
					System.out.println("Savings Account Created Successfully...!");
					System.out.println(account);
				}
				else if(acc_type.equalsIgnoreCase("Current")) {
					Account account = new CurrentAccount(acc_number, customer, balance);
					accounts.put(acc_number, account);
					System.out.println("Current Account Created Successfully...!");
					System.out.println(account);
				}
				else {
					System.out.println("Invalid Account Type...!");
				}
			}
		}
		else {
			System.out.println("Customer ID Does not Exist.....!");
		}
	}
	public void depositAmount(String dep_acc_number, double dep_amount) {
		if(accounts.containsKey(dep_acc_number)) {
			Account account = accounts.get(dep_acc_number);
			account.deposit(dep_amount);
			System.out.println(account);
		}
		else {
			System.out.println("Invalid Account Number");
		}
	}
	public void withdrawAmount(String wd_acc_number, double wd_amount) {
		if(accounts.containsKey(wd_acc_number)) {
			Account account = accounts.get(wd_acc_number);
			account.withdraw(wd_amount);
			System.out.println(account);
		}
		else {
			System.out.println("Invalid Account Number");
		}
	}
	public void checkBalance(String check_acc_number) {
		if(accounts.containsKey(check_acc_number)) {
			Account account = accounts.get(check_acc_number);
			System.out.println(account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number");
		}
	}
	public void getAccounts() {
		Collection<Account> accs = accounts.values();
		for(Account acc : accs) {
			System.out.println(acc);
		}
	}
	
}
