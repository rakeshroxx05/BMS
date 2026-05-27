package BANK;
import java.util.Scanner;
import account.Account;
public class bankservice {
	Scanner sc = new Scanner(System.in);
	public void start(Account acc) {
		int choice;
		do {
			System.out.println("\n === bank Menu ====");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. CheckBalance");
			System.out.println("4. Exit");
			System.out.println("Enter Choice: ");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.print("Enter Amount");
				double depositAmount =  sc.nextInt();
				acc.deposit(depositAmount);
			case 2:
				System.out.print("Enter amount");
				double withdrawamount = sc.nextInt();
				acc.withdraw(withdrawamount);
				break;
			case 3:
				acc.checkBalance();
				break;
			case 4:
				System.out.println("Thank You");
				break;
			default :
				System.out.println("invalid choice");
			}
			
		}
	}

}
