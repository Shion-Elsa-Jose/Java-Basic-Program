package oops;
class Parent {
	int a;
	
	public void parentmethod() {
		System.out.println("parent details");
	}
	
}
 
class Child extends Parent {
	int b;
	
	public void childmethod() {
		System.out.println("child details");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		Child ob=new Child();
		ob.childmethod();
		ob.parentmethod();
	}

}
