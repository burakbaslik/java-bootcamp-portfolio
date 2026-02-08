package WeekOne.PartFour.HomeworkFour;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<City> cities = Arrays.asList(
                new City("Istanbul", 15000000),
                new City("Ankara", 5500000),
                new City("Izmir", 4300000)
        );

        Map<String, Integer> cityMap = cities.stream()
                .collect(Collectors.toMap(
                        City::getCityName,
                        City::getPopulation
                ));

        System.out.println(cityMap);
    }
}
