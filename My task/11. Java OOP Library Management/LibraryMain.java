// Main class to show all OOP concepts.

public class LibraryMain {
    public static void main(String[] args) {
        // Encapsulation: private fields used through setters and getters
        System.out.println("--- Encapsulation ---");

        Book book1 = new Book();

        book1.setBookId(101);
        book1.setTitle("Java Basics");
        book1.setAuthor("James");
        book1.setPrice(1500);
        book1.displayInfo();
        System.out.println("Title: " + book1.getTitle());
        System.out.println("Author: " + book1.getAuthor());

        Book book2 = new Book(102, "OOP Concepts", "Sarah", 1800);
        book2.displayInfo();

        // Inheritance: Student and Librarian get methods from Person
        System.out.println("\n--- Inheritance ---");

        Student student = new Student("Jumaila", 1, "BIT");
        Librarian librarian = new Librarian("Nimal", 2, "Fiction");
        student.displayPerson();
        librarian.displayPerson();
        librarian.manageLibrary();

        // Abstraction and Polymorphism: parent type LibraryItem, Book object
        System.out.println("\n--- Abstraction and Polymorphism ---");
        LibraryItem item = new Book(103, "Polymorphism", "Alex", 2000);
        item.displayInfo();

        // Interface: Student and Book implement Borrowable
        System.out.println("\n--- Interface ---");
        student.borrowItem();
        book1.borrowItem();
        book1.returnItem();
        student.returnItem();

    }
}
