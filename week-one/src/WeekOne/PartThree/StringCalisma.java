package WeekOne.PartThree;

public class StringCalisma {
    //Bir kelime içinde başka iki kelimenin bulunma frekanslarını karşılaştıran metod, eşitse true değilse false
    //Örnek: Cümle: this is not,
    //1. kelime: is
    //2. kelime: not
    //Sonuç: false

    public static void main(String[] args) {
        checkFrequencies("This is not", "This", "is");

    }

    public static boolean checkFrequencies(String word, String s1, String s2){


        System.out.println(word.contains(s1));

        return true;
    }
}
