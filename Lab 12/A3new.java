// Write a program to create a custom exception named AgeException, get the age of 
// the user from command prompt (terminal) and if age is less than 18 it should throw 
// AgeException, also handle this exception in main method. [A]
import java.util.Scanner;
class AgeException extends Exception{
    public AgeException(String s){
        super(s);
    }
}

public class A3new {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age");
        int age=sc.nextInt();
        if(age<18){
            
        }

    }
}
