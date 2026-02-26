public class Book {
    String title;
    String author;

    // Constructor to set book details
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // How the book will look when printed
    public String toString() {
        return title + " by " + author;
    }
}