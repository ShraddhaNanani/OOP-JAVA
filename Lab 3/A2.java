import java.util.Scanner;
public class A2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter first number = ");
		double a=sc.nextDouble();

		System.out.print("enter second numbr = ");
		double b=sc.nextDouble();

		sc.nextLine();

		System.out.print("enter operition for your choice(addition,substrection,maltiplication,divesion,modulo: ");
		String s=sc.nextLine();

		if(s.equals("addition")){
			System.out.print("addition="+(a+b));
		}
		else if(s.equals("substrection")){
			System.out.println("substrection="+(a-b));
		}
		else if(s.equals("maltiplication")){
			System.out.println("maltiplication="+(a*b));
		}
		else if(s.equals("divesion")){
			System.out.println("divesion="+(a/b));
		}
		else System.out.println("modulo="+(a%b));
	}
}