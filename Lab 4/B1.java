import java.util.Scanner;

class LeapYearOrNot {
	void checkLeapYearOrNot(int year) {
		if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
			System.out.println("leap year");
		} else
			System.out.println("not leap year");
	}
}

public class B1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("enter year = ");
		int year = sc.nextInt();

		LeapYearOrNot leapYearOrNot = new LeapYearOrNot();
		leapYearOrNot.checkLeapYearOrNot(year);

	}
}