class Student {

    
    static class Marks {
        String subject;
        int score;

    
        Marks(String subject, int score) {
            this.subject = subject;
            this.score = score;
        }

        
        void display() {
            System.out.println("Subject: " + subject + ", Score: " + score);
        }
    }
}

    class StaticStudentDemo{
    public static void main(String[] args) {
        
        Student.Marks m1 = new Student.Marks("Mathematics", 90);
        Student.Marks m2 = new Student.Marks("Physics", 85);
        Student.Marks m3 = new Student.Marks("Chemistry", 88);
        Student.Marks m4 = new Student.Marks("English", 92);

        
        m1.display();
        m2.display();
        m3.display();
        m4.display();
    }
}