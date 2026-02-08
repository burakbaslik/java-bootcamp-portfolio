package WeekOne.PartTwo.Homework.Areahomework;

import java.util.Scanner;

public class Rectangle implements Shape {
    private int shortSide;
    private int longSide;

    public Rectangle(Scanner scanner) {
        System.out.print("Kısa kenar: ");
        this.shortSide = scanner.nextInt();
        System.out.print("Uzun kenar: ");
        this.longSide = scanner.nextInt();
    }

    @Override
    public double calculateArea() {
        return shortSide * longSide;
    }
}
