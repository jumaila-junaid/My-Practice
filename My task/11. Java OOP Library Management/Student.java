// Inheritance (extends Person) and Interface (implements Borrowable).

public class Student extends Person implements Borrowable {
    // student's own field
    private String course;

    public Student(String name, int id, String course) {
        // calls the parent constructor
        super(name, id);
        this.course = course;
    }

    @Override
    // overrides the parent method and adds the course
    public void displayPerson() {
        super.displayPerson();
        System.out.println("Course: " + course);
    }

    @Override
    // implements the Borrowable method
    public void borrowItem() {
        System.out.println(name + " borrowed a book.");
    }

    @Override
    // implements the Borrowable method
    public void returnItem() {
        System.out.println(name + " returned a book.");
    }

}
