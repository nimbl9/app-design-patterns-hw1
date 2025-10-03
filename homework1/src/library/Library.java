package library;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<Integer, Reader> readers = new HashMap<>();

    public void addBook(Book b) {
        books.put(b.getIsbn(), b);
    }

    public void removeBook(String isbn) {
        books.remove(isbn);
    }

    public void enlistReader(Reader r) {
        readers.put(r.getReaderId(), r);
    }

    public void removeReader(int id) {
        readers.remove(id);
    }

    public boolean giveOutBook(String isbn, int readerId) {
        Book b = books.get(isbn);
        Reader r = readers.get(readerId);

        if (b == null || r == null) {
            System.out.println("==================================");
            System.out.println("Ошибка, книга или читатель не найдены");
            System.out.println("==================================\n");
            return false;
        }

        if (b.takeOne()) {
            r.borrowBook(b);
            System.out.println("Книга \"" + b.getTitle() + "\" выдана читателю " + r.getFullName());
            return true;
        } else {
            System.out.println("==================================");
            System.out.println("Нет доступных экземпляров книги: " + b.getTitle());
            System.out.println("==================================\n");
            return false;
        }
    }

    public boolean takeBackBook(String isbn, int readerId) {
        Reader r = readers.get(readerId);
        Book b = books.get(isbn);

        if (r == null || b == null) {
            System.out.println("==================================");
            System.out.println("Ошибка: читатель или книга не найдены");
            System.out.println("==================================\n");
            return false;
        }

        if (r.getBorrowedBooks().contains(b)) {
            r.returnBook(b);
            b.returnOne();
            System.out.println("Книга \"" + b.getTitle() + "\" возвращена в библиотеку");
            return true;
        } else {
            System.out.println("==================================");
            System.out.println("У читателя нет книги на руках");
            System.out.println("==================================\n");
            return false;
        }
    }

    public void showBooks() {
        System.out.println();
        System.out.println("=========Каталог библиотеки=========");
        for (Book b : books.values()) {
            System.out.println(b);
        }
        System.out.println("==================================\n");
    }

    public void showReaders() {
        System.out.println("=========Список читателей=========");
        for (Reader r : readers.values()) {
            System.out.println(r);
        }
        System.out.println("==================================\n");
    }
}