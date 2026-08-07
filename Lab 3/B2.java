import java.util.Scanner;
public class B2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter Integer number = ");
		int n=sc.nextInt();

		int temp=n;
		int revers=0;
		int digit=0;

		while(n!=0){
			digit=n%10;
			revers=revers*10+digit;
			n=n/10;
		}

		if(temp==revers){
			System.out.println("palindrome number");
		}
		else System.out.println("not palindrome number");

	}
}