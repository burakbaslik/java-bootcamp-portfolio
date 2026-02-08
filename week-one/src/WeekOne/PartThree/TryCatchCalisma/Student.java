package WeekOne.PartThree.TryCatchCalisma;

import java.io.Serializable;


public class Student implements Serializable {
    private String name;
    private int age;
    private Course course;

    public Student(String name, int age, Course course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", course=" + course + "}";
    }
}


