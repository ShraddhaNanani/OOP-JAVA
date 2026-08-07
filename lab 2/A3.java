import java.util.Scanner;

public class A3 {
    public static void main(String[] args){
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        System.out.println("Sum = "+(a+b));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number = ");
        int c = sc.nextInt();

        System.out.print("Enter number = ");
        int d = sc.nextInt();

        System.out.print("Sum = "+(c+d));
    }    
}
