package system_desing;

class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return title + " - " + author + " ($" + price + ")";
    }
}

class Library {
    protected String libraryName;
    private Book[] books;
    private int count;

    public Library(String libraryName, int capacity) {
        this.libraryName = libraryName;
        this.books = new Book[capacity];
    }

    public void addBook(Book book) {
        if (book != null && count < books.length) {
            books[count++] = book;
        }
    }

    void showBooks() {
        System.out.println(libraryName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + books[i]);
        }
    }
}

public class LibraryTask {
    public static void main(String[] args) {
        Book b1 = new Book("Clean Code", "Robert C. Martin", 42.5);
        Book b2 = new Book("Effective Java", "Joshua Bloch", 50.0);
        Book b3 = new Book("DDIA", "Martin Kleppmann", 54.0);
        Book b4 = new Book("Pragmatic Programmer", "Andrew Hunt", 45.0);
        Book b5 = new Book("Algorithms", "CLRS", 80.0);

        Library lib1 = new Library("Library 1", 5);
        Library lib2 = new Library("Library 2", 5);

        lib1.addBook(b1);
        lib1.addBook(b2);
        lib1.addBook(b3);

        lib2.addBook(b2);
        lib2.addBook(b4);
        lib2.addBook(b5);

        lib1.showBooks();
        lib2.showBooks();
    }
}
