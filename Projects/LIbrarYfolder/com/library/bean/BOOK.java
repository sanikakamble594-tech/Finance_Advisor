package library.bean;

public class BOOK extends WrittenItem {
    public BOOK(int id, String title, int numCopies, String author) {
        super(id, title, numCopies, author);
    }

    @Override
    public void print() {
        System.out.println("[Book] " + toString());
    }
}