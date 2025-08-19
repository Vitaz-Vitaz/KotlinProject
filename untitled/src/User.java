import java.util.*;

public abstract class User {
    private String userId;
    private String name;
    private List<String> borrowedBooks;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }

    public abstract int getMaxBooks();
    public abstract int getLoanPeriod();

    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    @Override
    public String toString() {
        return String.format("ID: %s, Имя: %s, Тип: %s, Взято книг: %d/%d",
                userId, name, getClass().getSimpleName(), borrowedBooks.size(), getMaxBooks());
    }
}