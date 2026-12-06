public class ThreadDetailsPrinter {

    // synchronized: only one thread can print its details at a time
    public synchronized void printThreadDetails() {
        // Gets the thread that is running this method
        Thread currentThread = Thread.currentThread();
        System.out.println("---------------------------");
        System.out.println("Thread name: " + currentThread.getName());
        System.out.println("Priority: " + currentThread.getPriority());
        System.out.println("Is alive: " + currentThread.isAlive());
    }
}