import java.util.ArrayList;

public class Library {
    private String name;
    private ArrayList<Book> books;
    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book.getTitle());
    }
    public void borrowBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.borrowBook();
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }
    public void returnBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.returnBook();
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    public void searchBook(String keyword) {
        System.out.println("Search results for: " + keyword);
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(keyword) ||
                book.getAuthor().equalsIgnoreCase(keyword)) {
                System.out.println(book.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("No results found.");
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("All books in " + name + ":");
        for (Book book : books) {
            System.out.println(book.getDetails());
        }
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public String getName() {
        return name;
    }
}

