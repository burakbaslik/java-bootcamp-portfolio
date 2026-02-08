package WeekOne.PartOne;

import java.util.Random;
import java.util.Scanner;

public class SayiTahmin {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            Random random=new Random();
            int randomNum=random.nextInt(100);
            int sayac = 0;
            int tahmin=101;
            boolean temp = true;
            while (temp){
                System.out.println("Tahmin gir: ");
                tahmin = scanner.nextInt();
                sayac++;
                if (sayac == 5) break;

                if(tahmin > randomNum){
                    System.out.println("Yanlış tahmin ettin, daha düşük bir sayı \n ");
                }
                else if(tahmin < randomNum){
                    System.out.println("Yanlış tahmin ettin, daha yüksek bir sayı \n ");
                }
                else {
                    System.out.println("Doğru Tahmin");
                    temp = !temp;
                }
            }

        }

}
