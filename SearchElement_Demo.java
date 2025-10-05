//7.	Search for a given element in an array (Linear Search).

import java.util.Scanner;

class SearchElement {
    int arr[];
    int size;
    int k;
    Scanner sc = new Scanner(System.in); 

    void Accept() {
        System.out.println("Enter the size of the array:");
        size = sc.nextInt();

        arr = new int[size]; 
        System.out.println("Enter the elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    void Search() {
        System.out.println("Enter the value of k element:");
        k = sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                System.out.println("Element found: " + arr[i]);
            } 
        }

        sc.close(); 
    }
}

class SearchElement_Demo {
    public static void main(String args[]) {
        SearchElement se = new SearchElement();
        se.Accept();
        se.Search();
    }
}