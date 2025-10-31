/*1.	A final variable PI initialized to 3.14159.*/

import java.util.Scanner;

class FinalDemo{
    Scanner sc = new Scanner(System.in);
         final double PI = 3.14159;
         int radius;
         double area;

         FinalDemo(int radius , double area)
         {
            this.radius = radius;
            this.area = area;
         }

         void CalculateArea()
         {
           System.out.println("Enter the value of the radius:");
         radius = sc.nextInt();

         area = PI * radius * radius ;

         System.out.println(" Area of the Circle is :"+area);
       
         sc.close(); 
         }}
         
class AreaofCircle {
    public static void main(String args [])
    {   FinalDemo fd = new FinalDemo(29, 0);
        fd.CalculateArea();
        
        

    }


}

