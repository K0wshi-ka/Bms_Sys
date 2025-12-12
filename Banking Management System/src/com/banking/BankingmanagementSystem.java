package com.banking;
import java.util.Scanner;
public class BankingmanagementSystem {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		BankingService service = new BankingService();
		while(true) {
			System.out.println("*****************************************");
			System.out.println("***************Welcome to****************");
			System.out.println("*******Banking Management System*********");
			System.out.println("*****************************************");
			System.out.println("************1.  Create Customer  ********");
			System.out.println("************2.  Create Account   ********");
			System.out.println("************3.  Deposite Amount  ********");
			System.out.println("************4.  Withdraw Ammount ********");
			System.out.println("************5.   Check Balance   ********");
			System.out.println("************6.   View Accounts   ********");
			System.out.println("************7.      Exit         ********");
			System.out.println("*****************************************");
			System.out.println("*****************************************");
			int choice = scanner.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter ID: ");
				String id = scanner.next();
				System.out.println("Enter Name: ");
				String name = scanner.next();
				service.createCustomer(id,name);
				break;
			case 2:
				System.out.println("Enter Account Type: Savings/Current");
				String acc_type = scanner.next();
				System.out.println("Enter Account number: ");
				String acc_number = scanner.next();
				System.out.println("Enter Customer ID: ");
				String cust_id = scanner.next();
				System.out.println("Enter Balance: ");
				double balance = scanner.nextDouble();
				service.createAccount(acc_type,acc_number,cust_id,balance);
				break;
			case 3:
				System.out.println("Enter Account Number ");
				String dep_acc_number = scanner.next();
				System.out.println("Enter Amount ");
				double dep_amount = scanner.nextDouble();
				service.depositAmount(dep_acc_number,dep_amount);
				break;
			case 4:
				System.out.println("Enter Account Number ");
				String wd_acc_number = scanner.next();
				System.out.println("Enter Amount ");
				double wd_amount = scanner.nextDouble();
				service.withdrawAmount(wd_acc_number,wd_amount);
				break;	
			case 5:
				System.out.println("Enter Account Number ");
				String check_acc_number = scanner.next();
				service.checkBalance(check_acc_number);
				break;
			case 6:
				service.getAccounts();
				break;
			case 7:
				System.exit(0);
				break;
			default:
				System.out.println("Please Enter valid Option");
			}
		}
	}
}
