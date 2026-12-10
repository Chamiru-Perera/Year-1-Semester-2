public class ELearningPlatform {

    interface Enrollable {
        void enrollCourse(String courseName);
    }

    interface Teachable {
        void assignCourse(String courseName);
    }

    static class Student implements Enrollable {
        private String name;

        public Student(String name) {
            this.name = name;
        }

        @Override
        public void enrollCourse(String courseName) {
            System.out.println("Student " + name + " enrolled in course: " + courseName);
        }
    }

    static class Instructor implements Enrollable, Teachable {
        private String name;

        public Instructor(String name) {
            this.name = name;
        }

        @Override
        public void enrollCourse(String courseName) {
            System.out.println("Instructor " + name + " enrolled in course: " + courseName);
        }

        @Override
        public void assignCourse(String courseName) {
            System.out.println("Instructor " + name + " assigned to teach course: " + courseName);
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Perera");
        Instructor instructor = new Instructor("Dr.Smith");

        student.enrollCourse("Java Basics");

        instructor.enrollCourse("Advanced Java");
        instructor.assignCourse("Object-Oriented Programming");
    }
}