package basicprogram;

public class VariableTypes {
//instance variable
	int stid;
	String st_name;
	//static variable
	static String company_name="Luminar";
	public static void main(String[] args) {
		VariableTypes student1=new VariableTypes();
		System.out.println(student1.stid=200);
		System.out.println(student1.st_name="Shion Elsa Jose");
		System.out.println(student1.company_name);
		student1.mark();
		VariableTypes student2=new VariableTypes();
		System.out.println(student2.st_name="ANU");
		System.out.println(student2.company_name);
	}
public void mark() {
	int m=93;
	System.out.println(m);
}

}
