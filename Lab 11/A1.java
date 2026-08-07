/*
    Write a program that illustrates interface inheritance. Interface A is extended by A1 and 
A2. Interface A12 inherits from both A1 and A2.Each interface declares one constant 
and one method. Class B implements A12.Instantiate B and invoke each of its methods. 
Each method displays one of the constants.
*/

interface a{
    int A = 10;

    abstract void displayA();
}

interface a1 extends a{
    int A1 = 20;

    abstract void displayA1();

}

interface a2 extends a{
    int A2 = 30;

    abstract void displayA2();
}

interface a12 extends a1,a2{
    int A12 = 40;

    abstract void displayA12();

}

class B implements a12{

    public void displayA(){
        System.out.println("A = "+A);
    }

    public void displayA1(){
        System.out.println("A1 = "+A1);
    }

    public void displayA2(){
        System.out.println("A2 = "+A2);
    }

    public void displayA12(){
        System.out.println("A12 = "+A12);
    }
}

public class A1 {
    public static void main(String[] args){
        B b = new B();

        b.displayA();
        b.displayA1();
        b.displayA2();
        b.displayA12();
    }
}