// Each student is a separate thread that calculates their own result

public class StudentThread extends Thread {
    private String studentName;
    private int[] marks;
    private ResultReport report;

    public StudentThread(String studentName, int[] marks, ResultReport report) {
        super(studentName);
        this.studentName = studentName;
        this.marks = marks;
        this.report = report;
    }

    @Override
    // Calculates total, average and grade, then writes to the shared report
    public void run() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        double average = (double) total / marks.length;

        String grade;

        if (average >= 75) {
            grade = "A";
        } else if (average >= 60) {
            grade = "B";
        } else if (average >= 40) {
            grade = "C";
        } else {
            grade = "F";
        }

        report.addResult(studentName, total, average, grade);
    }
}
