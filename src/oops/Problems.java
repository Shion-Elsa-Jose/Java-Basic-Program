package oops;
interface Tv_Remote{
	public void color();
	public void material();
}
interface Smart_Tv_Remote extends Tv_Remote{
	public void wifi();
	public void touch();
}
class Tv implements Smart_Tv_Remote{

	@Override
	public void color() {
		System.out.println("PINK");
	}

	@Override
	public void material() {
		System.out.println("PLASTIC");
	}

	@Override
	public void wifi() {
		System.out.println("BSNL");
	}

	@Override
	public void touch() {
		System.out.println("touchung");
		
	}
	
}
public class Problems {

	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.color();
		ob.material();
		ob.touch();
		ob.wifi();
	}
}
