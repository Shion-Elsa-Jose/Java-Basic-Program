package methods;

public class ConstructorPgm {
	int stId;
	String stName;
	
	public ConstructorPgm(int stId,String stName)
	{
		this.stId=stId;
		this.stName=stName;
	}
	public void display()
	{
		System.out.println(stId);
		System.out.println(stName);
	}
	

	public static void main(String[] args) {
		ConstructorPgm ob=new ConstructorPgm(101,"hazel");
//		System.out.println(ob.stId);
//		System.out.println(ob.stName);
		ob.display();
				

	}

}
