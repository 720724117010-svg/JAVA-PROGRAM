class LibraryItem {
    int id, year;
    String title;

    static int count = 0;

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean restricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages, int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + restricted);
    }
}

class Magazine extends LibraryItem {
    int issue;
    String publisher;

    Magazine(int id, String title, int year, int issue, String publisher) {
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
    }
}

public class Inheritance10 {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book(1, "Java", 2025, "James", 300),
            new ReferenceBook(2, "DBMS", 2024, "Ravi", 500, 2, true),
            new Magazine(3, "Science", 2026, 10, "ABC")
        };

        for (LibraryItem item : items) {
            item.display();
            System.out.println("Late Fee: " + item.lateFee(5));
            System.out.println();
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}