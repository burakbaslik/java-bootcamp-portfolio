package WeekOne.PartFour.LambdaCase;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;


public class CaseMain {
    public static void main(String[] args) {


        List<Book> books = List.of(
                new Book("Sefiller", "Victor Hugo", 1862, 19.99, "Roman"),
                new Book("1984", "George Orwell", 1949, 14.50, "Distopya"),
                new Book("Java 101", "Burak Başlık", 2022, 29.99, "Eğitim"),
                new Book("Hayvan Çiftliği", "George Orwell", 1945, 9.99, "Distopya"),
                new Book("Suç ve Ceza", "Dostoyevski", 1866, 18.75, "Roman")
        );

        // 1. Predicate -> filtreleme kriteri (fiyat < 15)
        Predicate<Book> cheapBookFilter = book -> book.getPrice() < 15;

        // 2. Function -> dönüştürme (Book -> String, sadece başlık)
        Function<Book, String> titleMapper = Book::getTitle;

        // 3. Consumer -> çıktı işlemi (yazdırma)
        Consumer<String> printTitle = System.out::println;

        // Akışı oluştur ve uygula
        books.stream()
                .filter(cheapBookFilter)
                .map(titleMapper)
                .forEach(printTitle);

    }

    public static List<Book> filterBooks(List<Book> books, Function<Book, Boolean> filterFunc){
        List<Book> filteredBooks = new ArrayList<>();
        for (Book b: books){
            System.out.println("ss");
        }
        return filteredBooks;
    }

    @FunctionalInterface
    interface BookFilter {
        boolean test(Book book);
    }

}
