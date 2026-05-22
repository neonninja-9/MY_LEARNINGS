package oop;

public class association {
    static class Student {
        String name;

        public Student(String name) {
            this.name = name;
            System.out.println(name + " is created");

        }
    }

    static class Teacher {

        public Teacher(Student student) {
            System.out.println(student.name + " is asscociated with teacher");
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("gourav");
        Teacher t1 = new Teacher(s1);
    }

}
