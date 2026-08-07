/*
    Write a program in java if number is less than 10 and greater than 50, it generate the 
exception out of range. Else it displays the square of number.
*/

import java.util.Scanner;

class MyException extends Exception{
    MyException(String s){
        super(s);
    }
}

class SquareOfNumber{
    void getSquareOfNumber(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number = ");
        int number = sc.nextInt();

        try{
            if(number<10 || number > 50){
                throw new MyException("Number out of Range");
            }
            else{
                System.out.println("Squere = "+number*number);
            }
        }
        catch(MyException e){
            System.out.println(e.getMessage());
        }
    }
}

public class C {
    public static void main(String[] args){
        SquareOfNumber SOM = new SquareOfNumber();
        SOM.getSquareOfNumber();
    }
}
