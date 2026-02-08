package WeekOne.PartFour;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Calisma {
    public static void main(String[] args) {
        Function<Integer, Integer> doubleLambda = x-> {
            int a =1;
            int b = 3;
            return a*b;
        };

        System.out.println(doubleLambda.apply(15));

        BiFunction<Integer, Integer, String> tripleLambda = (x, y) -> "Sonuç" + x+ y;
        System.out.println(tripleLambda.apply(1,2));

        //Fonksiyonel Interface
        Calculator additionCalculator = (x,y) -> x+y;
        // Bu direkt Calculator implements eden bir AdditionCalculator kullanarak a+b return edecek fonksiyon oluşturuyor


        }

        interface Calculator{
        int calculator(int a, int b);
        }
    }

