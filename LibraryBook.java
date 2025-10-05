//1. Library Book Counter
//Create a LibraryBook class:
//•	Each time a new book is added, increment a static counter.
//•	Assign a unique bookID starting from 501.
//•	Write a method to display total books added so far.

public class LibraryBook {
    private static int bookCounter = 0; 
    private static int nextBookID = 501; 
    private int bookID;
    private String title;

    
    public LibraryBook(String title) {
        this.title = title;
        this.bookID = nextBookID++;
        bookCounter++;
    }

    
    public void displayBook() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
    }

    
    public static void displayTotalBooks() {
        System.out.println("Total books added: " + bookCounter);
    }
}
class LibraryBook_demo
{
    
    public static void main(String[] args) {
        LibraryBook b1 = new LibraryBook("Java Basics");
        LibraryBook b2 = new LibraryBook("Python Essentials");
        LibraryBook b3 = new LibraryBook("C++ for Beginners");

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

        LibraryBook.displayTotalBooks();
    }
}