package oops;
class Person{
	String name;
	int age;
}
class Student extends Person{
	int student_Id;
	public void display_student() {
		System.out.println("NAME: "+name);
		System.out.println("AGE: "+age);
		System.out.println("STUDENT ID: "+student_Id);
	}
}



public class Inheritance_Problem {

	public static void main(String[] args) {
		Student ob=new Student();
		ob.name="SHION ELSA JOSE";
		ob.age=22;
		ob.student_Id=101;
		ob.display_student();
		

	}

}
