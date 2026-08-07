import java.util.Scanner;
public class B1_1{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter temperature in Fahrenheit=");
		double F=sc.nextDouble();
		double C=(F-32)*5/9;

		System.out.println("temperature in Celsius="+C);

	}
}