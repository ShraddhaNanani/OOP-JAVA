import java.util.Scanner;

class PrimeOrNot {
    void checkPrimeOrNot(int number) {
        boolean flage = true;

        for (int i = 2; i < number; i++) {

            if (number % 2 == 0) {
                flage = false;
            }
        }
        if (flage) {
            System.out.println("Prime number");
        } else
            System.out.println("Not Prime number");
    }
}

public class A4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number");
        int number = sc.nextInt();

        PrimeOrNot POR = new PrimeOrNot();

        POR.checkPrimeOrNot(number);

    }
}