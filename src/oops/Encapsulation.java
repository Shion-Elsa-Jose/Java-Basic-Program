package oops;
class Student1{
	private int stId;
	private String name;
	private int age;
	public int getStId() {
		return stId;
	}
	public void setStId(int stId) {
		this.stId = stId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}

public class Encapsulation {

	public static void main(String[] args) {
	Student1 ob=new Student1();
	ob.setStId(123);
	ob.setName("ANU");
	ob.setAge(23);
	System.out.println(ob.getStId());
	System.out.println(ob.getName());
	System.out.println(ob.getAge());
	}

}
