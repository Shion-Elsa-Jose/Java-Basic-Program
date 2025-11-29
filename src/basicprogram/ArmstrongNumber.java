package basicprogram;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number:");
		int num=sc.nextInt();
		int temp=num;
		int sum=0;
		int rem=0;
		while(num>0)
		{
			rem=num%10;//153%10=3,15%10=5,1%10=1
			sum=sum+rem*rem*rem;//0+3*3*3=27,27+5*5*5=152,152+1=153
			num=num/10;//153/10=15,15/10=1
		}
		System.out.println("sum="+sum);
		if(temp==sum)
		{
			System.out.println("number is armstrong");
		}
		else
		{
			System.out.println("not armstrong");
		}
	}
	

}
