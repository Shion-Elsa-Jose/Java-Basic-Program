package basicprogram;

import java.util.Scanner;

public class ArrayCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size");
		int array_size=sc.nextInt();
	
		int[] arr=new int[array_size];
		int negative_count=0;
		int positive_count=0;
		int zeros_count=0;
		System.out.println("ENTER NUMBERS");
		for(int i=0;i<array_size;i++)
		{
			arr[i]=sc.nextInt();
			if(arr[i]>0)
			{
				
				positive_count++;
			}
			else if(arr[i]<0)
			{
				negative_count++;
			}
			else
			{
				zeros_count++;
			}
		}
		
		System.out.println("positive count="+positive_count);
		System.out.println("negative_count="+negative_count);
		System.out.println("zeros_count="+zeros_count);	
	}
}
