// Demonstrate the use of Super Keyword.

class SuperClass {
    int num = 100;

    SuperClass(){
        System.out.println("constructor of super class is called from sub class...!");
    }

    void display() {
        System.out.println("SuperClass num: " + num);
    }
}

class SubClass extends SuperClass {
    int num = 200;

    SubClass(){
        super();
    }

    void display() {
        System.out.println("SubClass num: " + num);
        System.out.println("Accessing SuperClass num using super: " + super.num);
        super.display();
    }
}

public class A3{
    public static void main(String[] args) {
        SubClass subClass = new SubClass();
        subClass.display();
    }
}