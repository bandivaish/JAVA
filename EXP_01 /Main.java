class Book {
    String title, author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, String a) {
        title = t;
        author = a;
    }

    // Overloaded constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println(title + " | " + author + " | Rs." + price);
    }
}

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam");
        Book b3 = new Book("The Alchemist", "Paulo Coelho", 350.0);

        b1.display();
        b2.display();
        b3.display();
    }
}


