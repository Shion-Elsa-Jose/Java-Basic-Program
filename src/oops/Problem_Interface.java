package oops;
class Monkey{
	public void jump() {
		System.out.println("MONKEY JUMP");
	}
	public void bite() {
		System.out.println("MONKEY BITE");
	}
}
class Human extends Monkey implements BasicAnimal{
	public void speak() {
		System.out.println("SPEAKING");
	}

	@Override
	public void eat() {
		System.out.println("eating");
		
	}

	@Override
	public void sleep() {
		System.out.println("sleeping");
		
	}
}
interface BasicAnimal{
	public void eat();
	public void sleep();
	
}
public class Problem_Interface {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.bite();
		ob.eat();
		ob.jump();
		ob.sleep();
		ob.speak();
	}

}
