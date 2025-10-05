/*4.	Local Inner Class in Loop – Multiplication Table
Create a class Table with a method printTable(int n).
o	Inside a loop, define a local inner class Multiply that prints multiplication results (n * i).
*/

class Table {
    void printTable(int n) {
        for (int i = 1; i <= 10; i++) {
            final int num = i; 

            class Multiply {
                void show() {
                    System.out.println(n + " x " + num + " = " + (n * num));
                }
            }

            new Multiply().show(); 
        }
    }
}
 class Multiplication{
    public static void main(String[] args) {
        Table t = new Table();
        t.printTable(5); 
    }
}