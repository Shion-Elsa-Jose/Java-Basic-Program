package basicprogram;

public class NestedNumber {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++)//i=1 i=2 i=3
		{
			for(int j=1;j<=i;j++)//j=1,j=2
			{
				System.out.print(j);//1 12 123 1234 12345
			}
			System.out.println();
			
		}

	}

}
