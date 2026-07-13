// ============ ABSTRACT CLASS ============
// Can have both abstract methods (no body) and concrete methods (with body).
// Can have fields (state), constructors, and any access modifier.
// A class can extend only ONE abstract class (single inheritance).
abstract class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    // Abstract method — subclasses MUST implement this
    public abstract void start();

    // Concrete method — shared implementation, inherited as-is
    public void honk() {
        System.out.println(name + " says: Beep beep!");
    }
}

// ============ INTERFACE ============
// Traditionally: only abstract method signatures (a pure "contract").
// Since Java 8: can also have default and static methods (with body).
// Fields are implicitly public static final (constants only, no real state).
// A class can implement MULTIPLE interfaces (simulates multiple inheritance).
interface Chargeable {
    // Implicitly public abstract
    void charge();

    // Default method — provides a body, can be overridden
    default void batteryStatus() {
        System.out.println("Battery status: OK");
    }
}

interface Trackable {
    void trackLocation();
}

// A class extends ONE abstract class but implements MULTIPLE interfaces
class ElectricCar extends Vehicle implements Chargeable, Trackable {

    public ElectricCar(String name) {
        super(name);
    }

    @Override
    public void start() {
        System.out.println(name + " starts silently (electric motor).");
    }

    @Override
    public void charge() {
        System.out.println(name + " is charging...");
    }

    @Override
    public void trackLocation() {
        System.out.println(name + " location tracked via GPS.");
    }
}

public class InterfaceVsAbstractExample {
    public static void main(String[] args) {
        ElectricCar car = new ElectricCar("Tesla");

        car.start();            // from abstract class (must override)
        car.honk();              // inherited concrete method from abstract class
        car.charge();            // from interface (must override)
        car.batteryStatus();     // inherited default method from interface
        car.trackLocation();     // from second interface
    }
}
