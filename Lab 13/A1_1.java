
class MyThread1 extends Thread {

    public void run() {
        try {
            while (true) {
                System.out.println("MyThread1 Run");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class MyThread2 extends Thread {

    public void run() {
        try {
            while (true) {
                System.out.println("MyThread2 Run");
                Thread.sleep(2000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class MyThread extends Thread{
    String massage;
    int time;

    MyThread(String massage,int time){
        this.massage = massage;
        this.time = time;
    }

    public void run(){
        try{
            while (true) {
                System.out.println(massage);
                Thread.sleep(time);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    
}

public class A1_1 {
    public static void main(String[] args) {
        MyThread1 m1 = new MyThread1();
        MyThread2 m2 = new MyThread2();
        m1.start();
        m2.start();
    }
}
