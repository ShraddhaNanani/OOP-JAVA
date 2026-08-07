/*
    The Transport interface declares a deliver () method. The abstract class Animal is the 
super class of the Tiger, Camel, Deer and Donkey classes. The Transport interface is 
implemented by the Camel and Donkey classes. Write a test program that initialize an 
array of four Animal objects. If the object implements the Transport interface, the 
deliver () method is invoked.
*/

interface Transport {
    abstract void deliver();
}

abstract class Animal {
    abstract void animalName();
}

class Tiger extends Animal {
    void animalName() {
        System.out.println("Animal Name = Tiger");
    }
}

class Camel extends Animal implements Transport {
    void animalName() {
        System.out.println("Animal Name = Camel");
    }

    public void deliver() {
        System.out.println("Deliver method call from Camel class");
    }
}

class Deer extends Animal {
    void animalName() {
        System.out.println("Animal Name = Deer");
    }
}

class Donkey extends Animal implements Transport {
    void animalName() {
        System.out.println("Animal Name = Donkey");
    }

    public void deliver() {
        System.out.println("Deliver method call from Donkey class");
    }
}

public class B1 {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];
        animals[0] = new Tiger();
        animals[1] = new Camel();
        animals[2] = new Deer();
        animals[3] = new Donkey();

        animals[0].animalName();
        animals[1].animalName();
        ((Transport) animals[1]).deliver();
        animals[2].animalName();
        animals[3].animalName();
        ((Transport) animals[3]).deliver();
    }
}
