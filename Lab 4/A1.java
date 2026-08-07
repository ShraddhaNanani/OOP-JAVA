import java.util.Scanner;
public class A1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter five subject marks");
		float a = sc.nextFloat();
		float b = sc.nextFloat();
		float c = sc.nextFloat();
		float d = sc.nextFloat();
		float e = sc.nextFloat();

		float Percentage = (a + b + c + d + e) / 5;

		A1 obj = new A1();
		obj.getDevision(Percentage);
	}

	void getDevision(float Percentage) {
		

		if (Percentage >= 60) {
			System.out.println("first division");
		} else if (Percentage >= 50) {
			System.out.println("second division");
		} else if (Percentage >= 40) {
			System.out.println("Third division");
		} else
			System.out.println("Fail");
	}
}