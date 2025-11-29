package basicprogram;

public class CalculatorSwitch {

	public static void main(String[] args) {
		int a=10;
		int b=5;
		int c;
		switch(2)
		{
		case 1:c=a+b;
		System.out.println("a+b="+c);
		break;
		case 2: c=a-b;
		System.out.println("a-b="+c);
		break;
		case 3:c=a*b;
		System.out.println("a*b="+c);
		break;
		case 4:c=a/b;
		System.out.println("a/b="+c);
		break;
		case 5:c=a%b;
		System.out.println("a%b="+c);
		break;
		default: System.out.println("invalid");
		}
	}
}
