package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparableComparatorDemo {
    private static class Student implements Comparable<Student> {
        private int id;
        private String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.id, other.id);
        }

        @Override
        public String toString() {
            return id + "-" + name;
        }
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();
        students.add(new Student(3, "Zoya"));
        students.add(new Student(1, "Aman"));
        students.add(new Student(2, "Bhavya"));

        Collections.sort(students);
        System.out.println("Sorted by id: " + students);

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student first, Student second) {
                return first.name.compareTo(second.name);
            }
        });
        System.out.println("Sorted by name: " + students);
    }
}
