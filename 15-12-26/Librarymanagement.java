
class LibraryItem {
    int id;
    String title;
    int year;
    static int count = 0;

    LibraryItem() {
        this(0, "Not Assigned", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem l) {
        this(l.id, l.title, l.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Borrowing: Not Allowed");
    }
}

class Magazine extends LibraryItem {
    int issue;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {
        super(id, title, year);
        this.issue = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue: " + issue);
        System.out.println("Publisher: " + publisher);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

public class Librarymanagement {
    public static void main(String[] args) {

        LibraryItem items[] = {
            new Book(101, "Java", 2024, "James", 300),
            new ReferenceBook(102, "Python", 2025,
                              "Guido", 500, 2, true),
            new Magazine(103, "Technology", 2026,
                         10, "ABC Publications")
        };

        for (LibraryItem item : items) {
            item.display();
            System.out.println("------------------");
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}