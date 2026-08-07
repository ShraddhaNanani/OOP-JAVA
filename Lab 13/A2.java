/*
    Write an application that executes two threads. One thread displays "Good Morning" 
every 1000 milliseconds & another thread displays "Good Afternoon" every 3000 
milliseconds. Create the threads by implementing the Runnable interface.
*/

class GoodMorning implements Runnable {
    public void run() {
        try {
            while (true) {
                System.out.println("Good Morning");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class GoodAfternoon implements Runnable {
    public void run() {
        try {
            while (true) {
                System.out.println("Good Afternoon");
                Thread.sleep(3000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class A2 {
    public static void main(String[] args) {
        GoodMorning gm = new GoodMorning();
        GoodAfternoon ga = new GoodAfternoon();

        Thread t1 = new Thread(gm);
        Thread t2 = new Thread(ga);

        t1.start();
        t2.start();
    }
}
