package WeekOne.PartThree.TryCatchCalisma;

import java.io.Serializable;

public class Course implements Serializable {
    private String courseName;
    private int credit;

    public Course(String courseName, int credit) {
        this.courseName = courseName;
        this.credit = credit;
    }

    @Override
    public String toString() {
        return "Course{name='" + courseName + "', credit=" + credit + "}";
    }
}
