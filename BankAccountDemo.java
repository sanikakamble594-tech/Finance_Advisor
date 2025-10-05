// Bank Account Tracker
//	Create a BankAccount class.
//	Each account has an accountNumber (auto-generated using a static variable, starts from 10001).
//	A static variable should keep track of the total accounts created.
//	A static method showTotalAccounts() displays the count.

class BankAccount {
     static int nextAccountNumber = 10001;
     static int totalAccounts = 0;

     int accountNumber;
    int age;
     String accountHolderName;
     double balance;


    BankAccount(String accountHolderName, int age, double balance) {
        this.accountNumber = nextAccountNumber++;
        this.accountHolderName = accountHolderName;
        this.age = age;
        this.balance = balance;
        totalAccounts++;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + accountHolderName);
        System.out.println("Age: " + age);
        System.out.println("Balance: " + balance);
    }

    static void showTotalAccounts() {
        System.out.println("Total accounts created: " + totalAccounts);
    }
}
class BankAccountDemo {
    public static void main(String args[]) {
        BankAccount b1 = new BankAccount("Sanika", 22, 100000);
        BankAccount b2 = new BankAccount("Shrushti", 21, 50000);
        BankAccount b3 = new BankAccount("Sahil", 22, 199999);
        BankAccount b4 = new BankAccount("Divya", 20, 30000000);
        BankAccount b5 = new BankAccount("Isha", 23, 4000000);

        b1.display();
        b2.display();
        b3.display();
        b4.display();
        b5.display();

        BankAccount.showTotalAccounts();        
    }
}