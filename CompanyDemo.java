/*	Create a Company class with:
o	Static variable companyName.
o	Static variable totalBranches.
•	Every time a new branch (object) is created, increment totalBranches.
•	Show that changing companyName reflects in all objects. */


class Company{
    static String companyName  = "Cipher pvt Ltd";
    static int totalBranches = 5;
    int total_employee;
    int total_domains;
    int total_positions;
    String address;
    double annual_profit;
   


    Company(int total_employee,int total_domains , int total_positions , String address , double annual_profit )
    {
       this.total_employee = total_employee;
       this.total_domains = total_domains;
       this.total_positions = total_positions;
       this.address = address;
       this.annual_profit = annual_profit;
       
       totalBranches++;


    }


    void display()
    {
       
        System.out.println("Total Employees:"+total_employee);
        System.out.println("Total Domains:"+total_domains);
        System.out.println("Address:"+address);
        System.out.println("ANNUAL PROFIT:"+annual_profit);
        System.out.println("*************-----------------***************");

    }

    void displayStatic()
    {
         System.out.println("Company Name:"+companyName);
          System.out.println("Total Branches:"+totalBranches);
    }
}

class CompanyDemo{
    public static void main(String args [])
    {
        Company c1 = new Company(50,6, 12,"Pimpri Chinchwad",100000000.00);
        Company c2 = new Company(54,4, 8,"Pimpri ",200000000.00);
        Company c3 = new Company(25,5, 10," Chinchwad",3000000.00);
        Company c4 = new Company(10,8,16 ,"Pimple Saudagar",10000.00);

        c1.display();
        c2.display();
        c3.display();
        c4.display();

        c1.displayStatic();
        c2.displayStatic();
        c3.displayStatic();
        c4.displayStatic();

        Company.companyName = "Cipher Global Ltd";

        System.out.println("\nAfter changing company name:");
         c1.displayStatic();
         c2.displayStatic();
         c3.displayStatic();
         c4.displayStatic(); 

    }
}
