//// ============ ABSTRACTION ============
//// Abstract class hides "how" and only defines "what" an Animal must do
//abstract class Animal {
//
//    // ============ ENCAPSULATION ============
//    // Private field — cannot be accessed directly from outside
//    private String name;
//    public String name2;
//
//    public Animal(String name) {
//        this.name = name;
//    }
//
//    // Controlled access through a public getter
//    public String getName() {
//        return name;
//    }
//
//    // Abstract method — no implementation here (abstraction)
//    public abstract void makeSound();
//
//    // Concrete method shared by all animals
//    public void sleep() {
//        System.out.println(name + " is sleeping... Zzz");
//    }
//}
//
//// ============ INHERITANCE ============
//// Dog "is-a" Animal — it inherits name, getName(), sleep()
//class Dog extends Animal {
//
//    public Dog(String name) {
//        super(name);
//    }
//
//    // ============ POLYMORPHISM (Overriding) ============
//    @Override
//    public void makeSound() {
//        System.out.println(getName() + " says: Woof! Woof!");
//        System.out.println(name2 + " i'm new name");
//    }
//
//    // ============ POLYMORPHISM (Overloading) ============
//    // Same method name, different parameters
//    public void fetch() {
//        System.out.println(getName() + " fetches the ball!");
//    }
//
//    public void fetch(String item) {
//        System.out.println(getName() + " fetches the " + item + "!");
//    }
//}
//
//class Cat extends Animal {
//
//    public Cat(String name) {
//        super(name);
//    }
//
//    @Override
//    public void makeSound() {
//        System.out.println(getName() + " says: Meow!");
//    }
//}
//
//public class OOPExample {
//    public static void main(String[] args) {
//
//        // Runtime polymorphism: parent reference, child objects
//        Animal myDog = new Dog("Bruno");
//        Animal myCat = new Cat("Whiskers");
//
//        myDog.makeSound();   // Bruno says: Woof! Woof!
//        myCat.makeSound();   // Whiskers says: Meow!
//
//        myDog.sleep();       // Inherited method: Bruno is sleeping... Zzz
//
//        // Overloading in action
//        Dog d = new Dog("Rocky");
//        d.fetch();           // Rocky fetches the ball!
//        d.fetch("stick");    // Rocky fetches the stick!
//
//        // Encapsulation: you CANNOT do myDog.name — it's private.
//        // You must use the getter:
//        System.out.println("Name via getter: " + myDog.getName());
//    }
//}

    //abstraction
//abstract class Animal {
//    private String name;
//
//    public Animal(String name) {
//        this.name = name;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getRandomName() {
//        return "shubhhhhhh 1";
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//
//}
//
////incapsulation
//class Dog extends Animal {
//    public Dog(String name) {
//        super(name);
//    }
//
//    public String getRandomName() {
//        return "shubhhhhhh 2";
//    }
//}
//
//public class OOPExample {
//    public static void main(String[] args) {
//        Animal a = new Dog("Bruno");
//
//        System.out.println(a.getName());
//        a.setName("Shubham Japkar");
//        System.out.println(a.getName());
//        System.out.println(a.getRandomName());
//    }
//}


//class Animal {
//    void makeSound() {
//        System.out.println("The animal makes a sound");
//    }
//}
//
//class Dog extends Animal {
//    void makeSound() {
//        System.out.println("The dog barks");
//    }
//}
//
//class Cat extends Animal {
//    void makeSound() {
//        System.out.println("The cat meows");
//    }
//}
//
//public class OOPExample {
//    public static void main(String[] args) {
//        // Parent reference pointing to parent object
//        Animal myAnimal = new Animal();
//
//        // Parent references pointing to Child objects (Polymorphic variables)
//        Animal myDog = new Dog();
//        Animal myCat = new Cat();
//
//        myAnimal.makeSound(); // Prints: The animal makes a sound
//        myDog.makeSound();    // Prints: The dog barks (Resolved at runtime)
//        myCat.makeSound();    // Prints: The cat meows (Resolved at runtime)
//    }
//}



//Abstraction
//interface ATM {
//    void withdraw(double amount);   // essential action
//}
//
//class SBIATM implements ATM {
//    public void withdraw(double amount) {
//        // hidden internal logic
//        System.out.println("Processing withdrawal...");
//        System.out.println("Cash dispensed: " + amount);
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        ATM atm = new SBIATM();
//        atm.withdraw();   /// Coder only has access to ATM, not code inside SBIATM
//    }
//}
//
//
//
////Inheritance
//class Animal {
//    void eat() { System.out.println("Eating"); }
//}
//
//class Dog extends Animal { //extend any class called inheritace
//    void bark() { System.out.println("Barking"); }
//}
//
//
////Polymorphism
//        //Runtime Polymorphism
//        class Animal {
//            void sound() {
//                System.out.println("Animal makes sound");
//            }
//        }
//
//        class Dog extends Animal {
//            void sound() {
//                System.out.println("Dog barks");
//            }
//        }
//
//        class Cat extends Animal {
//            void sound() {
//                System.out.println("Cat meows");
//            }
//        }
//
//        public class Main {
//            public static void main(String[] args) {
//                Animal a;
//
//                a = new Dog();
//                a.sound();   // Dog barks
//
//                a = new Cat();
//                a.sound();   // Cat meows
//            }
//        }
//
////Compile-Time Polymorphism
//        class Calculator {
//            int add(int a, int b) {
//                return a + b;
//            }
//
//            int add(int a, int b, int c) {
//                return a + b + c;
//            }
//        }
//
//        public static void main() {
//            Calculator c = Calculator();
//            c.add(1,1)
//        }

//Encapsulation
//class BankAccount {
//    private double balance; //// this is being hide when extract class
//
//    public void deposit(double amount) {
//        balance += amount;
//    }
//
//    public void withdraw(double amount) {
//        balance -= amount;
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//}
//
//public class OOPExample {
//    public static void main(String[] args) {
//        BankAccount acc = new BankAccount();
//
//        acc.deposit(5000);
//        acc.withdraw(2000);
//
//        System.out.println(acc.getBalance()); // 3000
//    }
//}