//interface Flyable {
//    void fly();
//}
//
//class Bird implements Flyable { ... }
//
//class Airplane implements Flyable { ... }
//
////Is a Bird an Airplane? ❌ No
////Can both fly? ✅ Yes
//
////From here Bird can extend multiple interface, that's why no need to write common code in Flyable interface class.
//
//
//
//abstract class Animal {
//
//    void eat() { ... }
//
//    void sleep() { ... }
//
//    abstract void makeSound();
//}
//
//class Dog extends Animal { ... }
//
//class Cat extends Animal { ... }
//
////Is a Dog an Animal? ✅ Yes
////Is a Cat an Animal? ✅ Yes
//
////For Dog and Cat need to write common code becouse both class can only extend one abstract class.


abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void sound(); // abstract method

    void sleep() { // concrete method
        System.out.println(name + " is sleeping...");
    }
}

// Interface
interface Flyable {
    void fly(); // abstract method
}

// Class using BOTH
class Bird extends Animal implements Flyable {

    Bird(String name) {
        super(name);
    }

    // Implement abstract method from Animal
    void sound() {
        System.out.println(name + " chirps");
    }

    // Implement method from interface
    public void fly() {
        System.out.println(name + " is flying");
    }
}

// Main class
public class InterfaceAbstract {
    public static void main(String[] args) {
        Bird b = new Bird("Sparrow");

        b.sound();   // from abstract class
        b.sleep();   // from abstract class (concrete)
        b.setName1("1111");   // from abstract class (concrete)
        b.fly();     // from interface
        System.out.println(b.name1);
    }
}