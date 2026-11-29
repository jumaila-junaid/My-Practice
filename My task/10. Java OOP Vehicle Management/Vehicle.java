// Java OOP - abstract class Vehicle.

// abstract class, so no object can be created from it
public abstract class Vehicle {
    // no body, each child class must write its own start()
    public abstract void start();

    // no body, each child class must write its own stop()
    public abstract void stop();
}
