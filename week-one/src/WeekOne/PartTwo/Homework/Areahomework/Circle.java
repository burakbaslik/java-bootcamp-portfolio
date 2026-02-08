package WeekOne.PartTwo.Homework.Areahomework;

import java.util.Scanner;

public class Circle implements Shape {
    private int radius;
    private final double PI = 3.14;

    public Circle(Scanner scanner) {
        System.out.print("Yarıçap: ");
        this.radius = scanner.nextInt();
    }

    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }
}
