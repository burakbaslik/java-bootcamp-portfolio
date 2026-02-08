package WeekOne.PartThree.OccurrencesofWord;
import java.util.*;

public class OoWordMain {

        public static void main(String[] args) {

            String text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit."+" Lorem ipsum dolor sit amet, consectetur elit lorem!";


            text = text.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();

            // Split the text into words
            String[] words = text.split("\\s+");

            // Count word frequencies using a HashMap
            Map<String, Integer> wordCounts = new HashMap<>();

            for (String word : words) {
                if (word.isEmpty()) continue;
                wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
            }

            // Sort the words alphabetically using TreeMap
            Map<String, Integer> sortedWordCounts = new TreeMap<>(wordCounts);

            // Display the results
            System.out.println("Word Frequencies (Alphabetically Sorted):\n");
            for (Map.Entry<String, Integer> entry : sortedWordCounts.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
}
