package account;
public class Account {
protected int accountnumber;
protected double balance;
public Account(int accountnumber,double balance)
{
	this.accountnumber=accountnumber;
	this.balance=balance;
	
}
public void deposit(double amount)
{
	balance=balance+amount;
	System.out.print(amount+"deposited");
}
public void withdraw(double amount)
{
	if(balance>=amount)
	{
		balance=balance-amount;
		System.out.println(amount+"withdraw");
	}
	else System.out.println("Insufficient balance");
}
public void checkBalance()
{
	System.out.println("current balance"+balance);
}
}