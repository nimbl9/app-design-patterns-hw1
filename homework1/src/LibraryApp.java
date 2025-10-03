import library.*;

public class LibraryApp {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("Кавказский пленник", "Л.Н. Толстой", "BOOK1", 2);
        Book b2 = new Book("Приключения барона Мюнхаузена", "Р.Э. Распе", "BOOK2", 1);
        Book b3 = new Book("Богатый папа, бедный папа", "Р. Кийосаки", "BOOK3", 3);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        Reader r1 = new Reader("Айтбаев Жеңіс Жұмабайұлы", 101);
        Reader r2 = new Reader("Серкебаев Мадияр Кайратович", 102);

        lib.enlistReader(r1);
        lib.enlistReader(r2);

        lib.showBooks();
        lib.showReaders();

        lib.giveOutBook("BOOK1", 101);
        lib.giveOutBook("BOOK2", 102);
        lib.giveOutBook("BOOK3", 101);

        lib.takeBackBook("BOOK1", 101);
        lib.takeBackBook("BOOK2", 102);

        lib.removeBook("BOOK3");
        lib.removeReader(102);

        lib.showBooks();
        lib.showReaders();
    }
}