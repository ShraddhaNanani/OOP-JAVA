import java.util.Scanner;

class MaxNumber{
	double findMaxNumber(double a,double b,double c){

		double max=(a>b)?((a>c)?a:c):(b>c)?b:c;

		return max;
	}
}

public class A3{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.println("enter first number ");
		double a=sc.nextDouble();

		System.out.println("enter second number ");
		double b=sc.nextDouble();

		System.out.println("enter thired number ");
		double c=sc.nextDouble();

		MaxNumber maxNumber = new MaxNumber();
		
		double max = maxNumber.findMaxNumber(a, b, c);

		System.out.println("maximum number = "+max); 

	}
}