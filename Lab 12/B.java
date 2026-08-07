/*
    Write a Java program that divides two numbers.  If Num1 or Num2 were not an integer, 
the program would throw a Number Format Exception. If Num2 were Zero, the program 
would throw an Arithmetic Exception. Display appropriate message for each exception.
*/

import java.util.Scanner;

class DividesTwoNumber {
    void dividesTwoNumber() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter number = ");
            String a = sc.next();

            System.out.println("Enter number = ");
            String b = sc.next();

            int num1 = Integer.parseInt(a);
            int num2 = Integer.parseInt(b);

            System.out.println("a/b = " + num1 / num2);
        } 
        catch (NumberFormatException NFE) {
            NFE.printStackTrace();
        } 
        catch (ArithmeticException AE) {
            AE.printStackTrace();
        }
    }
}

public class B {
    public static void main(String[] args) {
        DividesTwoNumber dividesTwoNumber = new DividesTwoNumber();
        dividesTwoNumber.dividesTwoNumber();
    }
}
