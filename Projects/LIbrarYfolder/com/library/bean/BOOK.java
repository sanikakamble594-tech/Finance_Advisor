package library.bean;

public class Book extends WrittenItem {
    
    Book(int id , String title , int numCopies,String author)
    {
        super(id,title,numCopies,author);
    }
    @Override
    void Print()
    {
        System.out.println("[Book]"+toString());
    }
}
