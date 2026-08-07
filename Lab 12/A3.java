/*
    Write a java program to create Custom Exception (DarshanUniException). Catch this 
exception using throw clause and print appropriate message.
*/

import java.util.Scanner;

class DarshanUniException extends Exception{
    DarshanUniException(String s){
        super(s);
    } 
}

class CheckString{
    void stringVelidation(String string){
        try{
            if(string.equals("Darshan University")){
                System.out.println("<---Write String--->");
            }
            else{
                throw new DarshanUniException("Invalied String");
            }
        }
        catch(DarshanUniException e){
            System.out.println(e.getMessage());
        }
    }
}

public class A3 {
    public static void main(String[] args){
        CheckString checkString = new CheckString();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String = ");
        String string = sc.nextLine();

        checkString.stringVelidation(string);
    }
}
