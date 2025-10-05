//Employee ID Generator
//•	Create an Employee class.
//•	Each employee should have a unique employeeID starting from 101.
//•	Skip IDs that are multiples of 7.
//•	Add a static method to print how many employees are created.

class Employee {
    private static int nextID = 101;
    private static int count = 0;

    private int employeeID;
    private String name;
    private int age;
    private double salary;

    
    Employee(String name, int age, double salary) {
        
        while (nextID % 7 == 0) {
            nextID++;
        }

        this.employeeID = nextID++;
        this.name = name;
        this.age = age;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Employee ID: " + employeeID);
    }

    static void displayTotalEmployees() {
        System.out.println("Total employees created: " + count);
    }
}

class EmployeeDemo {
    public static void main(String args[]) {
        Employee e1 = new Employee("Sanika", 20, 5000000);
        Employee e2 = new Employee("Monika", 21, 50000);
        Employee e3 = new Employee("Kanika", 22, 5000);
        Employee e4 = new Employee("Kashika", 22, 5000);
        Employee e5 = new Employee("Vaani", 29, 25000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayTotalEmployees();
    }
}