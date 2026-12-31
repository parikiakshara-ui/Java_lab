package Lab_1;

// Book Class
class Book {
    String title;
    String author;
    int price;

    // Default Constructor
    Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0;
    }

    // Parameterized Constructor
    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Overloaded Constructor
    Book(String title, String author) {
        this(title, author, 500);
    }

    // Display Method
    void display() {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : " + price);
        System.out.println();
    }
}

// Driver Class
public class main {

    public static void main(String[] args) {

        // Creating objects using different constructors
        Book b1 = new Book();
        Book b2 = new Book("Java Programming", "James Gosling", 600);
        Book b3 = new Book("Python Programming", "Guido van Rossum");

        System.out.println("----- Default Constructor -----");
        b1.display();

        System.out.println("----- Parameterized Constructor -----");
        b2.display();

        System.out.println("----- Overloaded Constructor -----");
        b3.display();
    }
}