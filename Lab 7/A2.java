import java.util.Scanner;

class FindAngle{
    void claculateAngle(int hour , int minute){
        double minuteAngle = minute*6;
        double hourAngle = hour*30 + minute*0.5;

        double finalAngle = Math.abs(hourAngle - minuteAngle);

        System.out.println("Angle = "+finalAngle);
    }
}

public class A2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour = ");
        int hour = sc.nextInt();
        
        System.out.print("Enter minute = ");
        int minute = sc.nextInt();

        FindAngle findAngle = new FindAngle();
        findAngle.claculateAngle(hour, minute);
    }
}
