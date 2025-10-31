class Course {
    String courseName;
    String instructor;
    int duration;

    
    Course(String courseName) {
        this.courseName = courseName;
        System.out.println("Course Name: " + courseName);
    }

    
    Course(String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
    }

    
    Course(String courseName, String instructor, int duration) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Duration: " + duration + " hours");
    }


    Course(int duration, String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Duration: " + duration + " hours");
    }
}

class Course_demo {
    public static void main(String[] args) {
        new Course("Java Basics");
        new Course("Python Essentials", "Dr. Mehta");
        new Course("Web Development", "Ms. Rao", 40);
        new Course(60, "Data Structures", "Mr. Kulkarni");
    }
}