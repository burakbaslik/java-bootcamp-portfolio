package WeekOne.PartTwo.NesneCalismasi;

public class Circle {
    int radius;
    String color;
    public Circle(int radius, String color){
        this.radius = radius;
        this.color = color;
    }

    public double getArea(){
        return Math.PI*radius*radius;
    }
}
