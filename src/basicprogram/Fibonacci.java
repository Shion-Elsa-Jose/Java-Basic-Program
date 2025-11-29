package basicprogram;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter number of terms:");
	int terms=sc.nextInt();
	int first=0;
	int second=1;
	System.out.println("fibonacci series");
	for(int i=0;i<=terms;i++)
	{
		System.out.println(first+"");
		int next=first+second;
		first=second;
		second=next;
	}

	}

}
