package basicprogram;

import java.util.Scanner;

public class ASD {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size");
		int array_size=sc.nextInt();
		int[] arr=new int[array_size];
		int pc=0;
		int nc=0;
		int z=0;
		System.out.println("enterbu");
		for(int i=0;i<array_size;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]>0) {
				pc++;
				
			}
			else if(arr[i]<0) {
				nc++;
				
			}
			else {
				z++;
			}
		}
System.out.println(pc);
System.out.println(nc);
System.out.println(z);
	}

}
