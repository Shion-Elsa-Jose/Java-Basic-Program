package basicprogram;

public class FirstProgramJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("Shion Elsa Jose");
System.out.print("Software Testing");
System.out.println(" SWT July Batch");
FirstProgramJava ob1=new FirstProgramJava();
ob1.add();
ob1.mul();
ob1.div();
ob1.sub();
	}
//addition
	public void add() {
		int a=10,b=35;
		int c;
		c=a+b;	
		System.out.println("Addition:"+c);
	}	
//multiplication	
		public void mul() {
			int a=2,b=5;
			int c;
			c=a*b;
			System.out.println("Multiplication:"+c);
		}		
//division		
		public void div() {
			int a=20,b=2;
			int c;
			c=a/b;
			System.out.println("Division:"+c);
		}
//subtraction		
		public void sub() {
			int a=50,b=20;
			int c;
			c=a-b;
			System.out.println("Subtraction:"+c);
		}	
	
}	