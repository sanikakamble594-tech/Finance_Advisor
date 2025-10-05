//6.	Copy all elements of one array to another.
 import java.util.Scanner;

class CopyArray {
    int arr[];   
    int arr1[];  
    int size;

    void Accept() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        size = sc.nextInt();

        arr = new int[size];
        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        sc.close();
    }

    void Cpy() {
        arr1 = new int[size]; 
        for (int i = 0; i < size; i++) {
            arr1[i] = arr[i]; 
        }
    }

    void Display() {
        System.out.println("Copied Array:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr1[i]);
        }
    }
}

public class CopyArray_Demo {
    public static void main(String args[]) {
        CopyArray ca = new CopyArray(); 
        ca.Accept();
        ca.Cpy();
        ca.Display();
    }
}