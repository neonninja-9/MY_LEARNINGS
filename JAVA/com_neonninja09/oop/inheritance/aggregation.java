
public class aggregation {
    static class Teacher {

    }

    static class Department {
        Teacher teacher;// Department has a reference of a teacher

        public Department(Teacher teacher) {
            this.teacher = teacher;
        }
    }

    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        Department CSE = new Department(t1);

        // Teacher object created OUTSIDE department.
        // Department only receives reference.

        // So:
        // Department does not fully own Teacher.
    }

}
