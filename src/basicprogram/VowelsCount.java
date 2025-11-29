package basicprogram;

public class VowelsCount {

	public static void main(String[] args) {
		String str="luminar technolab";
		int count=0;
		char[]arr=str.toCharArray();
		for(char ch:arr)
		{
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
			{
				count++;
			}
		}	
		System.out.println("number of vowels="+count);
	}

}
