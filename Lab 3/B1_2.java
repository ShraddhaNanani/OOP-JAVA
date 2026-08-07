import java.util.Scanner;
public class B1_2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter temperature in Celsius =");
		double C=sc.nextDouble();
		double F=C*9/5+32;

		System.out.println("temperature in Fahrenheit="+F);

	}
}