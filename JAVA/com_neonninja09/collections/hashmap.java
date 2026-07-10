import org.w3c.dom.ls.LSOutput;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

class Student{
    String name;
    int age;
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", age=" + age + '}';

    }
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Student other)) {
            return false;
        }
        if (this.name.equals(other.name) && this.age == other.age) {
            return true;
        }
        if(obj == null){
            return false;
        }
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, age);

    }

}
public class hashmap {
    HashMap<Student, int> map = new HashMap<>();
    map.put(new Student("gourav" , 18), 1);
    map.put(new Student("ishita" , 17) ,2);
    map.put(new Student("clera" , 17), 3);
    map.put(new Student("gourav" , 18),1 );
    System.out.println(map.size());

}