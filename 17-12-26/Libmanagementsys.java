class Libmanagementsys {

    String ISBN;
    String title;
    String author;

    static int totalBooks = 0;

    // Static Block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println("--------------------------");
    }

    // Constructor
    Libmanagementsys(String isbn, String t, String a) {

        ISBN = isbn;
        title = t;
        author = a;

        totalBooks++;
    }

    // Display Book Details
    void display() {

        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("--------------------------");
    }

    // Display Total Books
    static void displayTotalBooks() {

        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {

        Libmanagementsys b1 =
            new Libmanagementsys("ISBN101", "Java Programming", "James");

        Libmanagementsys b2 =
            new Libmanagementsys("ISBN102", "Python Basics", "Guido");

        Libmanagementsys b3 =
            new Libmanagementsys("ISBN103", "C Programming", "Dennis");

        Libmanagementsys b4 =
            new Libmanagementsys("ISBN104", "Data Structures", "Mark");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        Libmanagementsys.displayTotalBooks();
    }
}
