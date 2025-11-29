package methods;

import java.util.Scanner;

public class Bank {
	String bankname;
	String accountholdername;
	long accountnumber;
	String branch;
	double balance;
	public void display()
	{
		System.out.println("BANK DETAILS");
		System.out.println("BANK NAME"+bankname);
		System.out.println("ACCOUNT HOLDER NAME="+accountholdername);
		System.out.println("ACCOUNT NUMBER"+accountnumber);
		System.out.println("BRANCH"+branch);
		System.out.println("BALANCR"+balance);

	}
	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			System.out.println("DEPOSITED AMOUNT IS:"+amount);
			System.out.println("UPDATED AMOUNT IS:"+balance);
		}
	}
	
	public void withdraw(double amount)
	{
		if(amount>0 && amount<=balance)
		{
			balance=balance-amount;
			System.out.println("WITHDRAW AMOUNT IS:"+amount);
			System.out.println("REMAINING BALANCE IS:"+balance);
		}
		
	}
	public static void main(String[] args) {
	System.out.println("---BANK DETAILS---");
	Scanner sc=new Scanner(System.in);
	System.out.println("enter bank name");
	Bank b=new Bank();
	 
	System.out.println("enter bank name:");
	b.bankname=sc.nextLine();
	
	System.out.println("enter account holder name:");
	b.accountholdername=sc.nextLine();
	
	System.out.println("enter account number");
	b.accountnumber=sc.nextLong();
	sc.nextLine();
	
	System.out.println("enter branch name:");
	b.branch=sc.nextLine();
	
	System.out.println("enter balance");
	b.balance=sc.nextDouble();
	
	
	b.display();
	
	b.deposit(4000);
	
	b.withdraw(3000);
	
}	
}
