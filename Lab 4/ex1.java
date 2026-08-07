import java.util.Scanner;
public class ex1{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter number = ");
		int n=sc.nextInt();

		if((n & 1)!=0){
			System.out.print("number is odd");
		}
		else System.out.print("number is even");
	}
}