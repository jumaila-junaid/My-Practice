// Worker thread that prints its details using the shared printer

public class WorkerThread extends Thread {
    private ThreadDetailsPrinter printer;

    public WorkerThread(String name, ThreadDetailsPrinter printer) {
        super(name);
        this.printer = printer;
    }

    @Override
    // Runs when the thread starts
    public void run() {
        printer.printThreadDetails();
    }
}
