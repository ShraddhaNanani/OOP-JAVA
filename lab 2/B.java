import java.util.Scanner;

public class B {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

		System.out.print("enter distens in meters: ");
		double m=sc.nextDouble();

		System.out.println("feet="+m*3.28);
        sc.close();
    }
}
