package oops;
class Phone{
	public void phonemethod() {
		System.out.println("PHONE DETAILS");
	}
}
class Samsung extends Phone{
	public void samsungmethod() {
		System.out.println("samsung details");
	}
	
}
class Iphone extends Phone{
	public void iphonemethod() {
		System.out.println("iphone details");
	}
}

public class HierarchialInheritance {

	public static void main(String[] args) {
		Samsung ob=new Samsung();
		Iphone ob1=new Iphone();
		ob.phonemethod();
		ob.samsungmethod();
		ob1.iphonemethod();
		ob1.phonemethod();

	}

}
