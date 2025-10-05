//9.	Create a class Employee with name and basic salary. Constructor should calculate gross salary = basic + 20% HRA + 10% DA.

class Employee {
    String name;
    double basic_salary;
    double gross_salary;

    Employee(String name, double basic_salary) {
        this.name = name;
        this.basic_salary = basic_salary;
        gross_salary = basic_salary + (0.20 * basic_salary) + (0.10 * basic_salary);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: ₹" + basic_salary);
        System.out.println("Gross Salary: ₹" + gross_salary);
    }
}

class Employee_Demo {
    public static void main(String args[]) {
        Employee e1 = new Employee("Sanika", 50000);
        e1.display();
    }
}

