//	Create a class BillSplitter where total amount and number of friends are taken and split accordingly


public class BillSplitter {
    private double totalAmount;
    private int numberOfFriends;

    public BillSplitter(double totalAmount, int numberOfFriends) {
        this.totalAmount = totalAmount;
        this.numberOfFriends = numberOfFriends;
    }

    public void splitBill() {
        if (numberOfFriends <= 0) {
            System.out.println("Number of friends must be greater than zero.");
            return;
        }
        double amountPerPerson = totalAmount / numberOfFriends;
        System.out.printf("Each friend should pay: ₹%.2f\n", amountPerPerson);
    }

    public static void main(String[] args) {
        BillSplitter splitter = new BillSplitter(1000, 4);
        splitter.splitBill();
    }
}