package basicprogram;

public class StringProgram {

	public static void main(String[] args) {
		String s="Software Testing";
		String s1="Software";
		String s2="Testing";
		String s3="SOFTWARE TESTING";
		String s4="java";
		//equals
		System.out.println(s.equals(s3));
		System.out.println(s.equalsIgnoreCase(s3));
		//concat
		System.out.println(s1.concat(s2));
		System.out.println(2+3+5+s3+4+3);
		//contains
		System.out.println(s.contains(s2));
		System.out.println(s.contains("wd"));
		//startsWith & endsWith
		System.out.println(s.startsWith("HAI"));
		System.out.println(s3.endsWith("java"));
		//toUppercase&toLowercase
		System.out.println(s.toUpperCase());
		System.out.println(s2.toLowerCase());
		//charAt
		System.out.println(s4.charAt(0));
		//trim
		String s5="      shion";
		System.out.println(s5.trim());
		//length
		String s6="shion elsa jose";
		System.out.println(s6.length());
		//replace
		System.out.println(s.replace("Software", "hello"));
		//toCharArray
		String s7="abcdefghijkl";
		char[]c=s7.toCharArray();
		for(char temp:c)
		{
			System.out.println(temp);
		}
		//split
		String str="shion elsa jose";
		String[] arr=str.split(" ");
		for(String temp:arr)
		{
			System.out.println(temp);
		}
		
		
	}

	
}
