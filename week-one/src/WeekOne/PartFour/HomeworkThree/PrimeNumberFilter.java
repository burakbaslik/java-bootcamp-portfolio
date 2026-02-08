package WeekOne.PartFour.HomeworkThree;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class PrimeNumberFilter {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 21);

        List<Integer> primeNumbers = numbers.stream()
                .filter(PrimeNumberFilter::isPrime)
                .toList();

        System.out.println("Prime Numbers: " + primeNumbers);
    }

    public static boolean isPrime(int number) {
        return number > 1 &&
                IntStream.rangeClosed(2, (int) Math.sqrt(number))
                        .noneMatch(n -> number % n == 0);
    }
}

