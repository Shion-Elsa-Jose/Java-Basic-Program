package methods;

public class Area {

	public static void main(String[] args) {
	Area ob=new Area();
	ob.square();
	int ans=ob.rec(2, 5);
	System.out.println("area of rectangle="+ans);
	System.out.println("area of triangle"+ob.tri());
	ob.cir(5);
	}
	//area of square
	public void square()
	{
		int a=10;
		int c=a*a;
		System.out.println("area of square="+c);
		
	}
	
	//area of rectangle
	public int rec(int l,int b)
	{
		int c=l*b;
		return c;
		
	}
	//area of triangle
	public double tri()
	{
		double b=3,h=10;
		double c=0.5*b*h;
		return c;
	}
	//area of circle
	public void cir(int r)
	{
		double c=3.14*r*r;
		System.out.println("area of circle="+c);
		
	}
	
}
