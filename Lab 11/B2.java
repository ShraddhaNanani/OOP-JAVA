/*
    Write a Java program to create an interface Shape with the getArea() method. Create 
three classes Rectangle, Circle, and Triangle that implement the Shape interface. 
Implement the getArea() method for each of the three classes. 
*/

interface Shape {
    abstract double getArea();
}

class Rectangle implements Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }
}

class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return 3.14 * radius * radius;
    }
}

class Triangle implements Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double getArea() {
        return 0.5 * base * height;
    }
}

public class B2 {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 10);
        System.out.println("Area of Rectangle: " + rectangle.getArea());

        Shape circle = new Circle(7);
        System.out.println("Area of Circle: " + circle.getArea());

        Shape triangle = new Triangle(6, 8);
        System.out.println("Area of Triangle: " + triangle.getArea());
    }
}
