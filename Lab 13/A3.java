/*
    Write a program to create two threads, one thread will print odd numbers and second 
thread will print even numbers between 1 to 20 numbers.
*/

class Odd extends Thread{
    public void run(){
        try{
            for(int i=1 ; i<21 ; i=i+2){
                System.out.println("Odd = "+i);
                Thread.sleep(1000);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

class Even extends Thread{
    public void run(){
        try{
            for(int i=2 ; i<21 ; i=i+2){
                System.out.println("Even = "+i);
                Thread.sleep(1000);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

public class A3 {
    public static void main(String[] args){
        Odd odd= new Odd();
        Even even = new Even();
        
        odd.start();
        even.start();
    }
}
