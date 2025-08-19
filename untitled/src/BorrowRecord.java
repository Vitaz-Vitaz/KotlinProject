import java.time.LocalDate;

public record BorrowRecord(
        String userId,
        String bookIsbn,
        LocalDate borrowDate,
        LocalDate dueDate,
        LocalDate returnDate
) {
    public BorrowRecord(String userId, String bookIsbn, LocalDate borrowDate, LocalDate dueDate) {
        this(userId, bookIsbn, borrowDate, dueDate, null);
    }
}