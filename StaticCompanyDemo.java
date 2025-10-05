
class Company {
    String companyName;

   
    Company(String companyName) {
        this.companyName = companyName;
    }

    
    class Employee {
        String empName;
        double salary;

       
        Employee(String empName, double salary) {
            this.empName = empName;
            this.salary = salary;
        }

        
        void showDetails() {
            System.out.println("Employee Name: " + empName);
            System.out.println("Salary: " + salary);
            System.out.println("Company Name: " + Company.this.companyName);
            System.out.println("---------------------------");
        }
    }
}


public class StaticCompanyDemo {
    public static void main(String[] args) {
       
        Company c1 = new Company("Cipher");

       
        Company.Employee e1 = c1.new Employee("Sanika", 2000000.00);
        Company.Employee e2 = c1.new Employee("Ravi", 1500000.00);
        Company.Employee e3 = c1.new Employee("Ayesha", 1800000.00);

        e1.showDetails();
        e2.showDetails();
        e3.showDetails();
    }
}