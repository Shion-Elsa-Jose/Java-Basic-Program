package oops;
class Bird{
	private void parrot() {
		System.out.println("green");
		Bird ob=new Bird();
		ob.parrot();
	}
}
class Insect{
	void ant(){
		System.out.println("ANT");
	}
}
class Scooter{
	protected void panda() {
		System.out.println("PANDA");
	}
}

public class AccessModifier {

	public static void main(String[] args) {
		Bird ob1=new Bird();

		Insect ob2=new Insect();
		ob2.ant();
		
		Scooter ob3=new Scooter();
		ob3.panda();
}
}
