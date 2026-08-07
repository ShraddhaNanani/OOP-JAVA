/*
    The abstract vegetable class has three subclasses named Potato, Brinjal and Tomato. 
Write a java program that demonstrates how to establish this class hierarchy. Declare 
one instance variable of type String that indicates the color of a vegetable. Create and 
display instances of these objects. Override the toString() method of object to return a 
string with the name of vegetable and its color.
*/

abstract class Vegetable{
    String color;
    abstract public String toString();
}

class Potato extends Vegetable {

    Potato() {
        color = "Light brown";
    }

    public String toString() {
        return "Vegetable name : Potato\nVegetable color : " + color;
    }
}

class Brinjal extends Vegetable {

    Brinjal() {
        color = "Purple";
    }

    public String toString() {
        return "Vegetable name : Brinjal\nVegetable color : " + color;
    }
}

class Tomato extends Vegetable {

    Tomato() {
        color = "Red";
    }

    public String toString() {
        return "Vegetable name : Tomato\nVegetable color : " + color;
    }
}


public class A1 {
    public static void main(String[] args) {

        Potato p = new Potato();
        System.out.println(p.toString());
        System.out.println();
        Brinjal b = new Brinjal();
        System.out.println(b.toString());
        System.out.println();
        Tomato t = new Tomato();
        System.out.println(t.toString());
    }
}

