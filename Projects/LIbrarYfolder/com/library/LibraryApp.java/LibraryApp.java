package com.library;

import com.Library.bean.*;
import com.Library.service.LibraryManager;

import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManager manager = new LibraryManager();

        Item b1 = new Book(101, "Java Programming", 3, "Pooja Kale");
        Item j1 = new JournalPaper(107, "Artificial Intelligence", 2, "Z Patil", 2022);
        Item v1 = new Video(103, "Inception", 5, 14, "CN", "Science Fiction", 210);
        Item c1 = new CD(104, "Marathi", 4, 60, "Ajay-Atul", "Music");

        manager.addNewItem(b1);
        manager.addNewItem(j1);
        manager.addNewItem(v1);
        manager.addNewItem(c1);

        int choice;
        do {
            System.out.println("\n---------Library Menu---------");
            System.out.println("1. Display All Items");
            System.out.println("2. Search Item by ID");
            System.out.println("3. Add New Item");
            System.out.println("4. Remove Item by ID");
            System.out.println("5. Checkout Item");
            System.out.println("6. Checkin Item");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    manager.displayAllItems();
                    break;

                case 2:
                    System.out.print("Enter item ID to search: ");
                    int searchID = sc.nextInt();
                    Item found = manager.searchItem(searchID);
                    if (found != null) {
                        found.print();
                    }
                    break;

                case 3:
                    System.out.println("Enter item details (Book):");
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    Item newBook = new Book(id, title, copies, author);
                    manager.addNewItem(newBook);
                    break;

                case 4:
                    System.out.print("Enter item ID to remove: ");
                    int removeID = sc.nextInt();
                    manager.removeItem(removeID);
                    break;

                case 5:
                    System.out.print("Enter item ID to checkout: ");
                    int checkoutID = sc.nextInt();
                    Item checkoutItem = manager.searchItem(checkoutID);
                    if (checkoutItem != null) {
                        checkoutItem.checkOut();
                    }
                    break;

                case 6:
                    System.out.print("Enter item ID to checkin: ");
                    int checkinID = sc.nextInt();
                    Item checkinItem = manager.searchItem(checkinID);
                    if (checkinItem != null) {
                        checkinItem.checkIn();
                    }
                    break;

                case 0:
                    System.out.println("Exiting Library System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}