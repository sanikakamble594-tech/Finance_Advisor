package library.bean;

public interface LibraryOperation {
    void addNewItem(Item item);
    void displayAllItems();
    void removeItem(int id);
    Item searchItem(int id);
}
