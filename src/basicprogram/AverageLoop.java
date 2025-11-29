package basicprogram;

import java.util.Scanner;

public class AverageLoop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
		int sum=0;
		
		System.out.println("enter 10 values");
		
		for(int i=1;i<=10;i++)
		{
			int num=sc.nextInt();
			sum=sum+num;
		}
		int average=sum/10;
		System.out.println("average value="+average);
	}

}
