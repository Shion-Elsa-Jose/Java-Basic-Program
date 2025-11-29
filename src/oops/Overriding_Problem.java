package oops;
class Shape{
	public void area() {
		System.out.println("--AREA OF SHAPES--");
	}
}
class Rectangle extends Shape{
	int l;
	int b;

	@Override
	public void area() {
		super.area();
		int a=l*b;
		System.out.println("AREA OF RECTANGLE: "+a);
		
	}
	
}

class Circle extends Shape{
	int r;

	@Override
	public void area() {
		// TODO Auto-generated method stub
		super.area();
		double a=3.14*r*r;
		System.out.println("AREA OF CIRCLE: "+a);
	}
	
}
public class Overriding_Problem {

	public static void main(String[] args) {
		Rectangle ob=new Rectangle();
		ob.l=3;
		ob.b=5;
		ob.area();
		Circle ob1=new Circle();
		ob1.r=3;
		ob1.area();
		

	}

}
