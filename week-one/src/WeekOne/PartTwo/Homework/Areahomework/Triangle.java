package WeekOne.PartTwo.Homework.Areahomework;

import java.util.Scanner;

public class Triangle implements Shape {
    private int base;
    private int height;

    public Triangle(Scanner scanner) {
        System.out.print("Taban uzunluğu: ");
        this.base = scanner.nextInt();
        System.out.print("Yükseklik: ");
        this.height = scanner.nextInt();
    }

    @Override
    public double calculateArea() {
        return (base * height) / 2.0;
    }
}