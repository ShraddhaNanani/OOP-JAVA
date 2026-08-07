
class MyRunnable1 implements Runnable{
    public void run(){
        try{
            while(true){
                System.out.println("MyRunnable1 is run");
                Thread.sleep(1000);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}


class MyRunnable2 implements Runnable{
    public void run(){
        try{
            while(true){
                System.out.println("MyRunnable2 is run");
                Thread.sleep(5000);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

public class A1_2 {
    public static void main(String[] args){
        MyRunnable1 r1 = new MyRunnable1();
        MyRunnable2 r2 = new MyRunnable2();

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();
    }    
}
