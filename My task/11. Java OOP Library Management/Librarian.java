// Inheritance - Librarian extends Person.

public class Librarian extends Person {
    // librarian's own field
    private String section;

    public Librarian(String name, int id, String section) {
        // calls the parent constructor
        super(name, id);
        this.section = section;
    }

    @Override
    // overrides the parent method and adds the section
    public void displayPerson() {
        super.displayPerson();
        System.out.println("Section: " + section);
    }

    // librarian's own method
    public void manageLibrary() {
        System.out.println(name + " is managing the library.");
    }

}