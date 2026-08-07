import java.util.Scanner;


public class C {
    public static void main(String[] argg){

        House house = new House();

        house.setter();
        house.getter();
        double price =  house.calculatePrice();

        System.out.println("Total price = "+price);
    }    
}

class House{
    private String address;
    private int numberOfRooms;
    private double area;

    public void setter(){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Address = ");
        address = sc.next();
        System.out.print("Enter number of rooms = ");
        numberOfRooms = sc.nextInt();
        System.out.print("Enter Area = ");
        area = sc.nextDouble();
    }

    public double calculatePrice(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter price  per square meter = ");
        double price_per_square_meter = sc.nextDouble();

        return price_per_square_meter * area;
    }

    public void getter(){
        System.out.println();
        System.out.println("Address = "+address);
        System.out.println("Noumber of rooms = "+numberOfRooms);
        System.out.println("Area = "+area);
        System.out.println();
    }
}
