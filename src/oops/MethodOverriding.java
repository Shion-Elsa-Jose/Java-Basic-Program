package oops;

class Color{
	public void dark() {
		System.out.println("not bright");
	}
}
class Black extends Color{

	@Override
	public void dark() {
		System.out.println("Black color");
		
		super.dark();
	}
	
}
public class MethodOverriding {

	public static void main(String[] args) {
		Black ob=new Black();
		ob.dark();
	

	}

}
