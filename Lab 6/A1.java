import java.util.Scanner;

class Student{
    String name;
    int roll_no;
    double spi;
    String course;

    void getter(){
        System.out.println();
        System.out.println("<-----Student details----->");
        System.out.println("Name = "+name);
        System.out.println("Roll no. = "+roll_no);
        System.out.println("SPI = "+spi);
        System.out.println("course = "+course);
        System.out.println();
    }

    void setter(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name = ");
        name = sc.nextLine();
        System.out.print("Enter roll no. = ");
        roll_no = sc.nextInt();
        System.out.print("Enter spi = ");
        spi = sc.nextDouble();
        System.out.print("Enter course = ");
        course = sc.next();
    }
}

public class A1 {
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.setter();
        s2.setter();
        s3.setter();

        s1.getter();
        s2.getter();
        s3.getter();
    }
}
