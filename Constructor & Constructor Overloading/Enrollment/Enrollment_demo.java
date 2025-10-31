class Enrollment {

    void enrollStudent(String studentName) {
        System.out.println("Student Name: " + studentName);
    }

    void enrollStudent(String studentName, int studentAge) {
        System.out.println("Student Name: " + studentName);
        System.out.println("Age: " + studentAge);
    }

    void enrollStudent(String studentName, int studentAge, String email) {
        System.out.println("Student Name: " + studentName);
        System.out.println("Age: " + studentAge);
        System.out.println("Email: " + email);
    }
}
  class Enrollment_demo{
    public static void main(String[] args) {
        Enrollment e = new Enrollment();
        e.enrollStudent("Aarav");
        e.enrollStudent("Meera", 20);
        e.enrollStudent("Riya", 22, "riya@example.com");
    }
}