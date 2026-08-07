import java.util.Scanner;

class Palindrome {
	void checkNumberPalindromeOrNot(int number) {
		int temp = number;
		int revers = 0;
		int digit = 0;

		while (number != 0) {
			digit = number % 10;
			revers = revers * 10 + digit;
			number = number / 10;
		}

		if (temp == revers) {
			System.out.println("palindrome number");
		} else
			System.out.println("not palindrome number");
	}
}

public class B2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("enter Integer number = ");
		int number = sc.nextInt();

		Palindrome palindrome = new Palindrome();
		palindrome.checkNumberPalindromeOrNot(number);
	}
}