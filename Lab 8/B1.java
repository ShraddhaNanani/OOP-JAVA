import java.util.Scanner;

class Circle{

    final static double pi = 3.14159;

    void area(float radius){
        System.out.println("Area = "+(pi* radius * radius));
    }
}

public class B1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius  = ");
        float radius = sc.nextFloat();

        Circle circle = new Circle();
        circle.area(radius);
    }    
}
