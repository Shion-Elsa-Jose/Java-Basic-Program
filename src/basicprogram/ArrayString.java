package basicprogram;

import java.util.Scanner;

public class ArrayString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		String[]arr=new String[size];
		System.out.println("enter String");
		String name=sc.next();
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.next();
			
		}
		System.out.println("entered string");
		for(String temp:arr)
		{
			System.out.println(temp);
		}
	}

}
