// Thread that prints even numbers

public class EvenThread extends Thread {
    private NumberPrinter printer;

    public EvenThread(NumberPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        for (int i = 2; i <= 10; i += 2) {
            printer.printNumber("Even", i);
            try {
                // Delays the output by 0.5 seconds
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Even thread interrupted.");
            }
        }
    }
}
