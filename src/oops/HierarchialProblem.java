package oops;
class Member{
	String name;
	int age;
	long phonenumber;
	String address;
	int salary;
	public void printdetails() {
		System.out.println("NAME:"+name);
		System.out.println("age:"+age);
		System.out.println("phonenumber:"+phonenumber);
		System.out.println("address:"+address);
		System.out.println("salary:"+salary);
	}
}
class Employee extends Member{
	String memberspecialization;
	
}
class Manager extends Member{
	String department;
}

public class HierarchialProblem {

	public static void main(String[] args) {
		Employee ob=new Employee();
		Manager ob1=new Manager();
		
		ob.name="shion";
		ob.age=22;
		ob.phonenumber=23421;
		ob.address="asdres";
		ob.salary=334564;
		ob.memberspecialization="testing";
		
		ob1.name="hazel";
		ob1.age=32;
		ob1.phonenumber=123543;
		ob1.address="weref";
		ob1.salary=4323;
		ob1.department="HR";
		System.out.println("--EMPLOYEE DETAILS---");
		ob.printdetails();
		System.out.println("specialization:"+ob.memberspecialization);
		
		System.out.println("---manager details----");
		ob1.printdetails();
		System.out.println("department:"+ob1.department);
	}

}
