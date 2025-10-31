class Student {
    String name;
    int roll;
    double marks;

    
    Student(String name, int roll, double marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }


    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("-----------------------------");
    }

    
    void display(boolean showMarks) {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        if (showMarks) {
            System.out.println("Marks: " + marks);
        }
        System.out.println("-----------------------------");
    }

    
    void display(String gradeLogic) {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);

        String grade;
        if (marks >= 90) {
            grade = "A+";
        } else if (marks >= 75) {
            grade = "A";
        } else if (marks >= 60) {
            grade = "B";
        } else if (marks >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("Grade: " + grade);
        System.out.println("-----------------------------");
    }
}

class Student_Demo1 {
    public static void main(String args[]) {
        Student s1 = new Student("Sanika", 101, 88.5);

        s1.display();                     
        s1.display(true);               
        s1.display("grade");             
    }
}