package WeekOne.PartTwo.Homework.Areahomework;

import java.util.Scanner;

public class AreaHomework {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAlanını hesaplamak istediğin şekil hangisi?");
            System.out.println("1 - Üçgen\n2 - Kare\n3 - Dikdörtgen\n4 - Daire\n0 - Çıkış");

            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Kapanıyor");
                break;
            }

            Shape shape = null;

            switch (choice) {
                case 1 -> shape = new Triangle(scanner);
                case 2 -> shape = new Square(scanner);
                case 3 -> shape = new Rectangle(scanner);
                case 4 -> shape = new Circle(scanner);
                default -> System.out.println("Geçersiz seçim");
            }

            if (shape != null) {
                System.out.println("Sonuç: " + shape.calculateArea());
            }
        }

    }
}
