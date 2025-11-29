package basicprogram;

public class NewClass {

	public static void main(String[] args) {
		int a=45,b=43;
		System.out.println(a==b);
		int c;
		c=a;
		a=b;
		b=c;
		System.out.println("a="+a);
		System.out.println("b="+b);
		int i=10;
		int j=25;
		System.out.println("before swapping i="+i);
		System.out.println("before swapping j="+j);
		i=i+j;
		j=i-j;
		i=i-j;
		
		System.out.println("after swapping i="+i);
		System.out.println("after swapping j="+j);
		
		int q=17;
		int w;
		w=q%10;
		System.out.println(w);
		
	}
}
