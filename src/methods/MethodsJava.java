package methods;

public class MethodsJava {

	public static void main(String[] args) {
		MethodsJava ob=new MethodsJava();
		ob.add();
		int ans=ob.sub(30, 5);
		System.out.println("sub="+ans);
		System.out.println("mul="+ob.mul());
		ob.div(10, 2);	
	}
	//methods without return type& without arguments
	public void add()
	{
		int a=30,b=10;
		int c=a+b;
		System.out.println("sum="+c);
	}
//	methods with return type & with arguments
	public int sub(int a,int b)
	{
		int c=a-b;
		return c;
	}
	//method with return type & without arguments
	public int mul()
	{
		int a=2,b=5;
		int c=a*b;
		return c;
	}
	//methods without return type and with arguments
	public void div(int a,int b)
	{
		int c=a/b;
		System.out.println("div="+c);
	}
}
