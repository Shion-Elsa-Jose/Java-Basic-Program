package oops;

class Animal{
	public void animalmethod() {
		System.out.println("ANIMAL DETAILS");
	}
}

class Dog extends Animal{
	public void dogmethod() {
		System.out.println("DOG DETAILS");
	}
}

class Puppy extends Dog{
	public void puppymethod() {
		System.out.println("PUPPY DETAILS");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		Puppy ob=new Puppy();
		ob.puppymethod();
		ob.dogmethod();
		ob.animalmethod();
	}

}
