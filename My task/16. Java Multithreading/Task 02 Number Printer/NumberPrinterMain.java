public class NumberPrinterMain {
    public static void main(String[] args) throws InterruptedException {
        // One printer shared by both threads
        NumberPrinter printer = new NumberPrinter();

        OddThread oddThread = new OddThread(printer);
        EvenThread evenThread = new EvenThread(printer);

        // Starts both threads
        oddThread.start();
        evenThread.start();

        // Waits until both threads finish
        oddThread.join();
        evenThread.join();

        System.out.println("Printing completed.");
    }
}
