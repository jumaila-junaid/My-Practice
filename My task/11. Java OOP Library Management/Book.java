// Book - Encapsulation, Abstraction (extends LibraryItem), Interface (implements Borrowable).

public class Book extends LibraryItem implements Borrowable {
    // private, so only getters and setters can use them
    private int bookId;
    private String title;
    private String author;
    private double price;

    // default constructor
    public Book() {
    }

    // constructor with values
    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // getters and setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    // implements the abstract method of LibraryItem
    public void displayInfo() {
        System.out.println("Book Id: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    @Override
    // implements the Borrowable method
    public void borrowItem() {
        System.out.println(title + " has been borrowed.");
    }

    @Override
    // implements the Borrowable method
    public void returnItem() {
        System.out.println(title + " has been returned.");
    }

}
