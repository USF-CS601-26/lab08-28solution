package catalogWithHashMap;

import java.util.HashMap;
import java.util.Map;

// Implementation of the catalog using a hash map
public class LibraryCatalog {
    private HashMap<String, Book> bookMap;

    public LibraryCatalog() {
        bookMap = new HashMap<>();
    }

    /**
     * Add a book to the ArrayList books
     * @param title title of the book
     * @param author author of the book
     */
    public void addBook(String title, String author) {
        Book book = new Book(title, author);
        bookMap.put(title, book);
    }

    /**
     * Find the book by title and if it's available, check it out and return true.
     * If the book is not found or not available, return false
     * @param title title of the book
     * @return true if we could check out the book, and false otherwise
     */
    public boolean checkoutBook(String title) {
       Book book = bookMap.get(title);
       if (book == null)
           return false;
       else
           return book.checkout();
    }

    /**
     * Find the book by title (you can add a private method), and if it's currently checked out, return it to the library and return true.
     * If the book is not found or not checked out, return false.
     * @param title title of the book
     * @return true if we could return the book to the library, and false otherwise
     */
    public boolean returnBook(String title) {
        Book book = bookMap.get(title);
        if (book == null)
            return false;
        else
            return book.returnToLibrary();
    }

    /**
     * Print books that are not checked out
     */
    public void printAvailableBooks() {
        for (Map.Entry<String, Book> entry : bookMap.entrySet()) {
            Book book = entry.getValue();
            if (!book.isCheckedOut()) {
                System.out.println(book);
            }
        }
    }
}
