import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Test {
    private static Map<String, Book> books = new HashMap<>();
    private static Map<String, User> users = new HashMap<>();
    private static List<BorrowRecord> borrowHistory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSampleData();

        while (true) {
            showMainMenu();
            int choice = getIntInput("Выберите опцию: ");

            switch (choice) {
                case 1 -> manageBooks();
                case 2 -> manageUsers();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> searchBooks();
                case 6 -> viewOverdueBooks();
                case 7 -> {
                    System.out.println("Выход из системы...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Библиотечная система ===");
        System.out.println("1. Управление книгами");
        System.out.println("2. Управление пользователями");
        System.out.println("3. Взять книгу");
        System.out.println("4. Вернуть книгу");
        System.out.println("5. Поиск книг");
        System.out.println("6. Просроченные книги");
        System.out.println("7. Выход");
    }

    private static void manageBooks() {
        System.out.println("\n=== Управление книгами ===");
        System.out.println("1. Добавить книгу");
        System.out.println("2. Удалить книгу");
        System.out.println("3. Показать все книги");
        System.out.println("4. Назад");

        int choice = getIntInput("Выберите опцию: ");
        switch (choice) {
            case 1 -> addBook();
            case 2 -> removeBook();
            case 3 -> showAllBooks();
            case 4 -> {}
            default -> System.out.println("Неверный выбор!");
        }
    }

    private static void manageUsers() {
        System.out.println("\n=== Управление пользователями ===");
        System.out.println("1. Зарегистрировать пользователя");
        System.out.println("2. Показать всех пользователей");
        System.out.println("3. Назад");

        int choice = getIntInput("Выберите опцию: ");
        switch (choice) {
            case 1 -> registerUser();
            case 2 -> showAllUsers();
            case 3 -> {}
            default -> System.out.println("Неверный выбор!");
        }
    }

    private static void addBook() {
        System.out.println("\n=== Добавление книги ===");
        String isbn = getStringInput("ISBN: ");

        if (books.containsKey(isbn)) {
            System.out.println("Книга с таким ISBN уже существует!");
            return;
        }

        String title = getStringInput("Название: ");
        String author = getStringInput("Автор: ");

        Book book = new Book(isbn, title, author);
        books.put(isbn, book);
        System.out.println("Книга добавлена успешно!");
    }

    private static void removeBook() {
        System.out.println("\n=== Удаление книги ===");
        String isbn = getStringInput("Введите ISBN книги для удаления: ");

        if (books.remove(isbn) != null) {
            System.out.println("Книга удалена успешно!");
        } else {
            System.out.println("Книга не найдена!");
        }
    }

    private static void showAllBooks() {
        System.out.println("\n=== Все книги ===");
        if (books.isEmpty()) {
            System.out.println("Книг нет в библиотеке.");
            return;
        }

        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    private static void registerUser() {
        System.out.println("\n=== Регистрация пользователя ===");
        String userId = getStringInput("ID пользователя: ");

        if (users.containsKey(userId)) {
            System.out.println("Пользователь с таким ID уже существует!");
            return;
        }

        System.out.println("Тип пользователя:");
        System.out.println("1. Студент");
        System.out.println("2. Преподаватель");
        System.out.println("3. Гость");

        int typeChoice = getIntInput("Выберите тип: ");
        String name = getStringInput("Имя: ");

        User user;
        switch (typeChoice) {
            case 1 -> user = new Student(userId, name);
            case 2 -> user = new Faculty(userId, name);
            case 3 -> user = new Guest(userId, name);
            default -> {
                System.out.println("Неверный выбор типа!");
                return;
            }
        }

        users.put(userId, user);
        System.out.println("Пользователь зарегистрирован успешно!");
    }

    private static void showAllUsers() {
        System.out.println("\n=== Все пользователи ===");
        if (users.isEmpty()) {
            System.out.println("Пользователей нет.");
            return;
        }

        for (User user : users.values()) {
            System.out.println(user);
        }
    }

    private static void borrowBook() {
        System.out.println("\n=== Взятие книги ===");
        String userId = getStringInput("ID пользователя: ");
        String isbn = getStringInput("ISBN книги: ");

        User user = users.get(userId);
        Book book = books.get(isbn);

        if (user == null || book == null) {
            System.out.println("Пользователь или книга не найдены!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Книга уже взята!");
            return;
        }

        if (user.getBorrowedBooks().size() >= user.getMaxBooks()) {
            System.out.println("Лимит книг превышен! Макс: " + user.getMaxBooks());
            return;
        }

        LocalDate dueDate = LocalDate.now().plusDays(user.getLoanPeriod());
        BorrowRecord record = new BorrowRecord(userId, isbn, LocalDate.now(), dueDate);

        user.borrowBook(isbn);
        book.setAvailable(false);
        borrowHistory.add(record);

        System.out.println("Книга выдана успешно!");
        System.out.println("Вернуть до: " + dueDate);
    }

    private static void returnBook() {
        System.out.println("\n=== Возврат книги ===");
        String userId = getStringInput("ID пользователя: ");
        String isbn = getStringInput("ISBN книги: ");

        User user = users.get(userId);
        Book book = books.get(isbn);

        if (user == null || book == null) {
            System.out.println("Пользователь или книга не найдены!");
            return;
        }

        if (!user.getBorrowedBooks().contains(isbn)) {
            System.out.println("Этот пользователь не брал эту книгу!");
            return;
        }

        // Находим запись о выдаче
        BorrowRecord record = borrowHistory.stream()
                .filter(r -> r.userId().equals(userId) && r.bookIsbn().equals(isbn) && r.returnDate() == null)
                .findFirst()
                .orElse(null);

        if (record != null) {
            borrowHistory.set(borrowHistory.indexOf(record),
                    new BorrowRecord(record.userId(), record.bookIsbn(), record.borrowDate(), record.dueDate(), LocalDate.now()));
        }

        user.returnBook(isbn);
        book.setAvailable(true);

        System.out.println("Книга возвращена успешно!");
    }

    private static void searchBooks() {
        System.out.println("\n=== Поиск книг ===");
        System.out.println("1. По названию");
        System.out.println("2. По автору");
        System.out.println("3. По ISBN");

        int choice = getIntInput("Выберите критерий поиска: ");
        String searchTerm = getStringInput("Введите поисковый запрос: ");

        List<Book> results = new ArrayList<>();

        switch (choice) {
            case 1 -> {
                for (Book book : books.values()) {
                    if (book.getTitle().toLowerCase().contains(searchTerm.toLowerCase())) {
                        results.add(book);
                    }
                }
            }
            case 2 -> {
                for (Book book : books.values()) {
                    if (book.getAuthor().toLowerCase().contains(searchTerm.toLowerCase())) {
                        results.add(book);
                    }
                }
            }
            case 3 -> {
                Book book = books.get(searchTerm);
                if (book != null) {
                    results.add(book);
                }
            }
            default -> {
                System.out.println("Неверный выбор!");
                return;
            }
        }

        System.out.println("\nРезультаты поиска (" + results.size() + "):");
        for (Book book : results) {
            System.out.println(book);
        }
    }

    private static void viewOverdueBooks() {
        System.out.println("\n=== Просроченные книги ===");
        LocalDate today = LocalDate.now();
        boolean found = false;

        for (BorrowRecord record : borrowHistory) {
            if (record.returnDate() == null && record.dueDate().isBefore(today)) {
                User user = users.get(record.userId());
                Book book = books.get(record.bookIsbn());

                if (user != null && book != null) {
                    long daysOverdue = ChronoUnit.DAYS.between(record.dueDate(), today);
                    System.out.println("Пользователь: " + user.getName() +
                            ", Книга: " + book.getTitle() +
                            ", Просрочено дней: " + daysOverdue);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Просроченных книг нет.");
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите число!");
            }
        }
    }

    private static void initializeSampleData() {
        // Добавляем тестовые книги
        books.put("123", new Book("123", "Война и мир", "Лев Толстой"));
        books.put("456", new Book("456", "Преступление и наказание", "Федор Достоевский"));
        books.put("789", new Book("789", "Мастер и Маргарита", "Михаил Булгаков"));

        // Добавляем тестовых пользователей
        users.put("stu1", new Student("stu1", "Иван Иванов"));
        users.put("fac1", new Faculty("fac1", "Петр Петров"));
        users.put("gue1", new Guest("gue1", "Анна Сидорова"));
    }
}