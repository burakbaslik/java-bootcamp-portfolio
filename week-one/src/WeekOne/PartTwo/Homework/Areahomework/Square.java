package WeekOne.PartTwo.Homework.Areahomework;

import java.util.Scanner;

public class Square implements Shape {
    private int side;

    public Square(Scanner scanner) {
        System.out.print("Kenar uzunluğu: ");
        this.side = scanner.nextInt();
    }

    @Override
    public double calculateArea() {
        return side * side;
    }
}

