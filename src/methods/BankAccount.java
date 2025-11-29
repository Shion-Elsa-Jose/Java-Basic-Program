package methods;

public class BankAccount {
	int accountnumber;
	String accountholdername;
	int balance;
	
public BankAccount(int accountnumber,String accountholdername,int balance)
{
	this.accountnumber=accountnumber;
	this.accountholdername=accountholdername;
	this.balance=balance;
}

public void display()
{
	System.out.println(accountnumber);
	System.out.println(accountholdername);
	System.out.println(balance);
}

	public static void main(String[] args) {
		BankAccount ob=new BankAccount(123,"Hazel",1000);
		BankAccount ob1=new BankAccount(456,"Aiden",2000);
		BankAccount ob2=new BankAccount(789,"Austin",500);
		BankAccount ob3=new BankAccount(231,"Ram",200);
		ob.display();
		ob1.display();
ob2.display();
ob3.display();
	}

}
