/*
    Write a java program that implements a multi-thread application that has 
three threads. First thread generates random integer every 1 second and if 
the value is even, second thread computes the square of the number and 
prints. If the value is odd, the third thread will print the value of cube of 
the number.
*/

class GeneratesNumber extends Thread {
    public void run() {
        
        try {
            while (true) {
                int number = (int)(Math.random()*10);
                if(number%2==0){
                    new Square(number).start();
                }
                else{
                    new Cube(number).start();
                }
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Square extends Thread{
    int number;

    Square(int number){
        this.number = number;
    }

    public void run(){
        try{    
            System.out.println("Square of number "+number+" = "+number*number);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

class Cube extends Thread{
    int number;

    Cube(int number){
        this.number = number;
    }

    public void run(){
        try{    
            System.out.println("Cube of number "+number+" = "+number*number*number);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

public class B2 {
    public static void main(String[] args) {
        GeneratesNumber generatesNumber = new GeneratesNumber();
        generatesNumber.start();
    }
}
