package oops;

import java.util.Scanner;

interface Bank{
	public void deposit(double amount);
	public void withdraw(double amount);
	public void balance();
}
class SBI implements Bank {
    double bal;

    SBI(double initialBalance) {
        bal = initialBalance;
    }
    @Override
    public void deposit(double amount) {
    	bal=bal+amount;
    	System.out.println("DEPOSITED AMOUNT "+amount+" TO SBI ACCOUNT");
    }
 @Override
    public void withdraw(double amount) {
    	if(amount<=bal) {
    		bal=bal-amount;
    		System.out.println("WITHDRAWN AMOUNT "+amount+" FROM SBI ACCOUNT");
    	}
    	else {
    		System.out.println("INSUFFICIENT BALANCE!");
    	}
    }
    @Override
    public void balance() {
    	System.out.println("SBI Balance: ₹" + bal);
    }
    }
class HDFC implements Bank {
    double bal;

    HDFC(double initialBalance) {
        bal = initialBalance;
    }   
    @Override
    public void deposit(double amount) {
    	bal += amount;
        System.out.println("Deposited ₹" + amount + " to HDFC account.");	
    }
    @Override
    public void withdraw(double amount) {
    	if (amount <= bal) {
            bal -= amount;
            System.out.println("Withdrawn ₹" + amount + " from HDFC account.");
        } else {
            System.out.println("Insufficient balance in HDFC account!");
        }
    }
    @Override
    public void balance() {
    	 System.out.println("HDFC Balance: ₹" + bal);
    }
} 
public class BankProblem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//SBI
		System.out.print("Enter initial balance for SBI: ");
        double sbiBal = sc.nextDouble();
        Bank sbi = new SBI(sbiBal);

        System.out.print("Enter deposit amount for SBI: ");
        sbi.deposit(sc.nextDouble());

        System.out.print("Enter withdraw amount for SBI: ");
        sbi.withdraw(sc.nextDouble());

        sbi.balance();

        System.out.println("----------------------------");

        //HDFC
        System.out.print("Enter initial balance for HDFC: ");
        double hdfcBal = sc.nextDouble();
        Bank hdfc = new HDFC(hdfcBal);
        
        System.out.print("Enter deposit amount for HDFC: ");
        hdfc.deposit(sc.nextDouble());

        System.out.print("Enter withdraw amount for HDFC: ");
        hdfc.withdraw(sc.nextDouble());

        hdfc.balance();
	}

}














