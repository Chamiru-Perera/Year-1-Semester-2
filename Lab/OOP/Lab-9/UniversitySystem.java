public class UniversitySystem {

    static class Student {
        private String studentId;
        private String studentName;

        static String universityName;

        public Student(String studentId, String studentName) {
            this.studentId = studentId;
            this.studentName = studentName;
        }

        public void displayStudentInfo() {
            System.out.println("Student ID: " + studentId);
            System.out.println("Student Name: " + studentName);
            System.out.println("University: " + universityName);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Student.universityName = "SLIIT city uni";

        Student s1 = new Student("S001", "Perera");
        Student s2 = new Student("S002", "Jayalath");
        Student s3 = new Student("S003", "Rajapaksha");

        System.out.println("=== Initial University Info ===");
        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();

        Student.universityName = "SLIIT";

        System.out.println("=== After University Name Change ===");
        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();
    }
}