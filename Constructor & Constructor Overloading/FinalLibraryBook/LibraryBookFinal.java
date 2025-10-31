/*Create a class LibraryBook with the following requirements:
1.	A final variable BOOK_ID that gets initialized in the constructor.
2.	A normal variable title.
3.	A method showDetails() that prints book ID and title.
4.	In main(), create two book objects with different IDs and titles.
5.	Try to reassign BOOK_ID after initialization and observe what happens.*/


class LibraryBook{

    final int BOOK_ID = 10001;
    String title;

    LibraryBook(String title)
{
    this.title = title;
}

void showDisplay()
{
    System.out.println("Book ID:"+BOOK_ID);
    System.out.println("Title:"+title);
}



}

class LibraryBookFinal{
    public static void main(String[] args) {
        LibraryBook lb = new LibraryBook("IKIGAI");
        LibraryBook lb1 = new LibraryBook("BUILD DONT TALK");

        lb.showDisplay();
        lb1.showDisplay();
    }
}