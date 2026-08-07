import java.util.Scanner;
public class ex2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter number = ");
		int n=sc.nextInt();

		System.out.print("enter string = ");
		String s=sc.nextLine();

		int digit,reversN=0;

		while(n!=0){
			digit=n%10;
			reversN=reversN*10+digit;
			n=n/10;
		}

		System.out.println("revers number is = "+reversN);

		
	}
}