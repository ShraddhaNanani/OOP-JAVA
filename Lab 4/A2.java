import java.util.Scanner;

class EvenOrOdd{
	void checkEvenOrOdd(int number){
		if(number%2==0){
			System.out.println("even number ");
		}
		else System.out.println("odd number ");
	}
}

public class A2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter number = ");
		int number=sc.nextInt();

		EvenOrOdd evenOrOdd = new EvenOrOdd();
		evenOrOdd.checkEvenOrOdd(number);
	}
}