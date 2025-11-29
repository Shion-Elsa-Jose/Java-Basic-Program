package oops;

public class MethodOverloading {
	
	public void add() {
	int a=10;
	int b=4;
	int c=a+b;
	System.out.println(c);
	}
	
	public void add(double a,int b) {
	double c=a+b;
		System.out.println(c);
}
	public void add(int b,int a) {
		long c=a+b;
		System.out.println(c);
		
	}
	public void add(int c,double a,int b) {
		double d=a+b+c;
		System.out.println(d);
		
	}
	public void add(int a,double b) {
		double c=a+b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		MethodOverloading ob=new MethodOverloading();
		ob.add();
		ob.add(10, 20);
		ob.add(1, 60);
		ob.add(2, 40.5, 30);
		ob.add(1, 20.3);

	}

}
