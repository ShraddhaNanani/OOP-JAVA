import java.util.Scanner;
public class A3{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.print("enter Length=");
		double l=sc.nextDouble();

		System.out.print("enter Width=");
		double w=sc.nextDouble();

		System.out.println("area of rectangle = "+l*w);
	}
}