package WeekOne.PartTwo;
import java.util.Arrays;

public class calisma {
    public static void main(String[] args){
        //Bir arrayi tersine çevrilmiş arraya dönüştürecek
            int[] dizi = {1,2,3,4,5,6};

            System.out.println("Orijinal dizi: " + Arrays.toString(dizi));

            // Diziyi tersine çevirir
            for (int i = 0; i < dizi.length/2; i++) {
                int temp = dizi[i];
                dizi[i] = dizi[dizi.length - 1 - i];
                dizi[dizi.length - 1 - i] = temp;
            }

            System.out.println("Ters çevrilmiş dizi: " + Arrays.toString(dizi));
    }

}


