public class PrinterService {
    
    // synchronized: only one employee can print at a time
    public synchronized void printDocument(String employeeName, String documentName) {
        System.out.println(employeeName + " started printing: " + documentName);
        try {
            // Simulates the time taken to print
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Printing interrupted for " + employeeName);
        }
        System.out.println(employeeName + " finished printing: " + documentName);
    }
}
