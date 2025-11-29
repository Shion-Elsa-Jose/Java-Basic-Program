package oops;
interface Fruit{
	public void color();
	public void rate();
}
interface Flower extends Fruit{
	public void smell();
	
}
class Jasmine implements Flower{

	@Override
	public void color() {
		System.out.println("pink");
		
	}

	@Override
	public void rate() {
		System.out.println("100");
		
	}

	@Override
	public void smell() {
		System.out.println("good");
	}

public class Interface_Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
}
