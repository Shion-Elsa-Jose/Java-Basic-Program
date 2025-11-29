package basicprogram;

public class BloodDonation {

	public static void main(String[] args) {
		int age=2;
		int weight=50;
		if(age>=18) {
			if(weight>=50) {
				System.out.println("eligible for blood donation");
			}
			else {
				System.out.println("not eligible underweight");
			}
		}
		else {
			System.out.println("not eligible age should be above 18");
	}

}
	}
