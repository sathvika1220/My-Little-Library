public class Main {
    public static void main(String[] args) {

        // Create the library
        Library library = new Library("City Central Library");

        // Add books
        library.addBook(new Book("The Alchemist", "Paulo Coelho", "Fiction"));
        library.addBook(new Book("Clean Code", "Robert Martin", "Technology"));
        library.addBook(new Book("Atomic Habits", "James Clear", "Self-Help"));

        // Show all books
        library.showAllBooks();

        // Borrow a book
        library.borrowBook("Clean Code");

        // Try borrowing same book again
        library.borrowBook("Clean Code");

        // Return it
        library.returnBook("Clean Code");

        // Search
        library.searchBook("Paulo Coelho");
    }
}

Book b = new Book("The Alchemist", "Paulo Coelho", "Fiction");
library.addBook(b);
```

// **Output you'll see:**
// ```
// Added: The Alchemist
// Added: Clean Code
// Added: Atomic Habits
// All books in City Central Library:
// The Alchemist | Paulo Coelho | Fiction | Available
// Clean Code | Robert Martin | Technology | Available
// Atomic Habits | James Clear | Self-Help | Available
// Clean Code has been borrowed.
// Clean Code is already borrowed!
// Clean Code has been returned.
// Search results for: Paulo Coelho
// The Alchemist | Paulo Coelho | Fiction | Available