package basicprogram;

import java.util.Scanner;

public class MultidimArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[][] arr=new int[3][2];
		System.out.println("enter values");
		for(int i=0;i<3;i++)//input
		{
			for(int j=0;j<2;j++)
				
			{
				arr[i][j]=sc.nextInt();
			}
			
		}
		System.out.println("entered values are:");//output
		for(int i=0;i<3;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr[i][j]+"  ");
			}
			System.out.println();//new line
		}
		
		
	}

}
