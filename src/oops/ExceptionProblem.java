package oops;

public class ExceptionProblem {

	public static void main(String[] args) {
		try {
			String s=null;
			System.out.println(s.length());
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("haiii");
		try {
			int a=2,b=0;
			double c=a/b;
			System.out.println(c);
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage());
		}
	}

}
