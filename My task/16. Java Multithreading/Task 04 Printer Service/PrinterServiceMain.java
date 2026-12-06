public class PrinterServiceMain {
    public static void main(String[] args) throws InterruptedException {
        // One printer shared by all employees
        PrinterService printer = new PrinterService();

        EmployeeThread employee1 = new EmployeeThread("Employee-1", printer, "Report.pdf");
        EmployeeThread employee2 = new EmployeeThread("Employee-2", printer, "Invoice.pdf");
        EmployeeThread manager = new EmployeeThread("Manager", printer, "contract.pdf");

        // Gives the manager the highest priority
        manager.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Employee-1 priority: " + employee1.getPriority());
        System.out.println("Employee-2 priority: " + employee2.getPriority());
        System.out.println("Manager priority: " + manager.getPriority());

        // Starts all employee threads
        employee1.start();
        employee2.start();
        manager.start();

        // Waits until all print jobs are completed
        employee1.join();
        employee2.join();
        manager.join();

        System.out.println("All print jobs completed.");
    }
}
