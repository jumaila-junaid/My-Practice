// Inheritance - base class for Student and Librarian.

public class Person {
    // protected, so child classes can use them
    protected String name;
    protected int id;

    // sets name and id
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // shows name and id, child classes can reuse or override it
    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }

}
