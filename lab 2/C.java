import java.util.Scanner;
public class C{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.print("enter Character : ");
		String c=sc.next();

		if(c.equals("a") || c.equals("e") || c.equals("i") || c.equals("o") || c.equals("u") || c.equals("A") || c.equals("I") || c.equals("O") || c.equals("U") || c.equals("E")){
			System.out.println("vowel Character");
		}
		else System.out.println("constant character");
		sc.close();
	}
}