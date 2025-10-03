package library;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String fullName;
    private int readerId;
    private List<Book> borrowed = new ArrayList<>();

    public Reader(String fullName, int readerId) {
        this.fullName = fullName;
        this.readerId = readerId;
    }

    public String getFullName() { return fullName; }
    public int getReaderId() { return readerId; }

    public void borrowBook(Book b) {
        borrowed.add(b);
    }

    public void returnBook(Book b) {
        borrowed.remove(b);
    }

    public List<Book> getBorrowedBooks() {
        return borrowed;
    }

    @Override
    public String toString() {
        return "Читатель #" + readerId + " " + fullName;
    }
}