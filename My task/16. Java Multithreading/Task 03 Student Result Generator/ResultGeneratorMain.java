public class ResultGeneratorMain {
    public static void main(String[] args) throws InterruptedException {
        // One report shared by all threads
        ResultReport report = new ResultReport();

        StudentThread student1 = new StudentThread("Kumar", new int[] { 85, 90, 78 }, report);
        StudentThread student2 = new StudentThread("Nimal", new int[] { 60, 55, 70 }, report);
        StudentThread student3 = new StudentThread("Kamal", new int[] { 30, 45, 35 }, report);

        // Starts all student threads; each calculates its own result
        student1.start();
        student2.start();
        student3.start();

        // Waits until all student threads finish
        student1.join();
        student2.join();
        student3.join();

        // false means the thread has completed
        System.out.println("Kumar thread alive? " + student1.isAlive());
        System.out.println("Nimal thread alive? " + student2.isAlive());
        System.out.println("Kamal thread alive? " + student3.isAlive());

        report.printReport();
    }
}
