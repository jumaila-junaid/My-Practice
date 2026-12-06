public class ResultReport {
    // Shared report written by all student threads
    private String report = "";
    private int resultCount = 0;

    // synchronized: only one thread can write to the report at a time
    public synchronized void addResult(String studentName, int total, double average, String grade) {
        report = report + studentName + " | Total: " + total
                + " | Average: " + String.format("%.2f", average)
                + " | Grade: " + grade + "\n";
        resultCount++;
    }

    public void printReport() {
        System.out.println("===== Student Result Report =====");
        System.out.print(report);
        System.out.println("Total results written: " + resultCount);
    }
}
