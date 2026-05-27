package main;
import java.util.Scanner;
import user.User;
import account.Account;
import account.currentAccount;
import account.savingsAccount;
import BANK.bankservice;


public class Main {
	public static void main(String args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("*******BANK MANAGEMENT SYSTEM*******");
		System.out.print("User id: ");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter user name: ");
		String name = sc.nextLine();
		User u=new User(id,name);
		System.out.println("\nUser Created Successfully");
		u.displayUser();
		System.out.println("\nSelect Account Type");
		System.out.println("1. Savings Account");
		System.out.println("2. current Account");
		int type=sc.nextInt();
		System.out.println("Enter Account number: ");
		int accNo=sc.nextInt();
		System.out.print("Enter intial balance: ");;
		double balance=sc.nextDouble();
		Account acc;
		if(type==1) {
			
		}
	}

}
