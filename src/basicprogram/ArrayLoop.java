package basicprogram;

import java.util.Scanner;

public class ArrayLoop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size");
		int array_size=sc.nextInt();
		int[]arr=new int[array_size];
		System.out.println("enter numbers");
		for(int i=0;i<array_size;i++)
		{
			arr[i]=sc.nextInt();
			
		}
		System.out.println("entered number");
		for(int i=0;i<array_size;i++)
		{
			System.out.println(arr[i]);
		}
	}

}
