//8.	Create a class Book which stores name, author, price. Add constructors to initialize:
//o	Default values
//	Parameterized values
//	Only name and author, with price defaulting to ₹100

class Book {
    String name;
    String author;
    double price;


    Book()
    {
        name = "Build dont talk";
        author = "Raj Shamani";
        price = 250;
    }

    Book(String name , String author , double price )
    {
        this.name = name;
        this.author = author;
        this.price = price;
    }

    Book(String name , String author )
    {
        this.name = name;
        this.author = author;
         price = 100;
    }

    void Display()
    {
        System.out.println("Name:"+name);
        System.out.println("Auhtor:"+author);
        System.out.println("Price:"+price);
        System.out.println("-------------------------");
    }

}
class Book_Demo{
    public static void main(String[] args) {
        Book b1 =  new Book();
        Book b2 = new Book ("Too good to be true","Prajkta koli",500);
        Book b3 =  new Book("Lifes amazing fact","Gaur Gopal Das");

        b1.Display();
        b2.Display();
        b3.Display();
    }
}
