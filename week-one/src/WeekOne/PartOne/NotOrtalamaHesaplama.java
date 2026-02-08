package WeekOne.PartOne;

import java.util.Scanner;

public class NotOrtalamaHesaplama {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user how many grades they want to enter
        System.out.println("Kaç adet not gireceksin? ");

        int numberOfGrades = scanner.nextInt();
        int temp;
        int sum = 0;
        int actualGradesEntered = 0;

        System.out.println("Notunu gir:");

        for (int i = 0; i < numberOfGrades; i++) {
            temp = scanner.nextInt();

            if (temp == 101) {
                break;
            }

            sum += temp;
            actualGradesEntered++;

            System.out.println("Diger notunu gir:");
        }

        if (actualGradesEntered > 0) {
            System.out.println("Not ortalaman:");
            System.out.println(sum / actualGradesEntered);
        } else {
            System.out.println("Not girmemissin");
        }
    }

}
