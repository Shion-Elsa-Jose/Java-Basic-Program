package oops;
abstract class Car{
	public void speed() {
		System.out.println("SPEED OF CAR");
	}
	abstract public void color();
	abstract public void milege();
	
}
class Bmw extends Car{
	@Override
	public void color() {
		System.out.println("COLOR BMW: BLUE");
		
	}

	@Override
	public void milege() {
		System.out.println("MILAGE BMW: 100");
		
	}
}

class Jaguar extends Car{

	@Override
	public void color() {
		System.out.println("JAGUAR COLOR: BLACK");
		
	}

	@Override
	public void milege() {
		System.out.println("JAGUAR MILEGE: 200");
		
	}
	
}
public class Abstraction_Program {

	public static void main(String[] args) {
		Bmw ob=new Bmw();
		ob.color();
		ob.milege();
		Jaguar ob1=new Jaguar();
		ob1.color();
		ob1.milege();
		ob.speed();
		ob1.speed();

	
	}
	}

