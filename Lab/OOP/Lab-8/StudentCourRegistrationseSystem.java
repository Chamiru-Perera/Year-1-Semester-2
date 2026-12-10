public class StudentCourRegistrationseSystem {

    static class Course {
        private String courseCode;
        private String courseTitle;

        public Course(String courseCode, String courseTitle) {
            this.courseCode = courseCode;
            this.courseTitle = courseTitle;
        }

        public void displayCourseDetails() {
            System.out.println("Course Code: " + courseCode + ", Course Title: " + courseTitle);
        }
    }

    static class Student {
        private String studentID;
        private String studentName;
        private Course[] courses = new Course[3];
        private int courseCount = 0;

        public Student() {}

        public Student(String studentID, String studentName) {
            this.studentID = studentID;
            this.studentName = studentName;
        }

        public void enrollCourse(Course course) {
            if (courseCount < 3) {
                courses[courseCount] = course;
                courseCount++;
            } else {
                System.out.println("You can enroll in a maximum of 3 courses..");
            }
        }

        public void displayStudentDetails() {
            System.out.println("Student ID: " + studentID);
            System.out.println("Student Name: " + studentName);
            System.out.println("Enrolled Courses:");
            for (int i = 0; i < courseCount; i++) {
                courses[i].displayCourseDetails();
            }
        }
    }

    public static void main(String[] args) {
        Course c1 = new Course("SE1020", "Object Oriented Programming");
        Course c2 = new Course("IT1160", "Discrete Mathematics");
        Course c3 = new Course("IT1150", "Technical Writing");

        Student student = new Student("It24103026", "Perera W.C.K.");
        student.enrollCourse(c1);
        student.enrollCourse(c2);
        student.enrollCourse(c3);

        student.displayStudentDetails();
    }
}