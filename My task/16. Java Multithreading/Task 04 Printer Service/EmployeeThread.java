// Each employee is a separate thread that sends a print job

public class EmployeeThread extends Thread {
    private String employeeName;
    private PrinterService printer;
    private String documentName;

    public EmployeeThread(String employeeName, PrinterService printer, String documentName) {
        super(employeeName);
        this.employeeName = employeeName;
        this.printer = printer;
        this.documentName = documentName;
    }

    @Override
    // Sends the print job to the shared printer
    public void run() {
        printer.printDocument(employeeName, documentName);
    }
}
