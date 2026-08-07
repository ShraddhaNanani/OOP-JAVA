import java.util.Scanner;
public class C1{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter first number = ");
		int a=sc.nextInt();

		System.out.print("enter second number = ");
		int b=sc.nextInt();

		System.out.print("enter thired number = ");
		int c=sc.nextInt();

		if(a>b){
			if(a>c){
				System.out.println("largest number = "+a);
			}
			else{
				System.out.println("largest number = "+c);
			}
		}
		else{
			if(b>c){
				System.out.println("largest number = "+b);
			}
			else{
				System.out.println("largest number = "+c);
			}
		}
	}
}