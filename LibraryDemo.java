
class LibraryBook {
    static int cnt = 0;
    static int nextBookID = 501;

    int bookID;
    String title;
    String author;

    
    LibraryBook(String title, String author) {
        this.bookID = nextBookID++;
        this.title = title;
        this.author = author;
        cnt++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
    }

    public static void displayTotalBooks() {
        System.out.println("Total books added: " + cnt);
    }
}

class LibraryDemo {
    public static void main(String args[]) {
        LibraryBook lb = new LibraryBook("One Indian Girl", "Chetan Bhagat");
        LibraryBook lb1 = new LibraryBook(" Life Amazing secret", "Gaur Gopal Das");
        LibraryBook lb2 = new LibraryBook("C Programming Language", " Dennis Ritchie");
        LibraryBook lb3 = new LibraryBook("Ikigai", " Hecor Garcia");

        lb.display();
        lb1.display();

        LibraryBook.displayTotalBooks(); 
    }
}




