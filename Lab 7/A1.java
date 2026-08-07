import java.util.Scanner;

class Circle{
    void area(float radius){
        System.out.println("Area = "+(Math.PI * radius * radius));
    }
}

public class A1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius  = ");
        float radius = sc.nextFloat();

        Circle circle = new Circle();
        circle.area(radius);
    }    
}
