package WeekOne.PartFour.LambdaCase;

public class Book {
    String title;
    String author;
    int publicationYear;
    double price;
    String genre;

    public Book(String title, String author, int publicationYear, double price, String genre) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.price = price;
        this.genre = genre;
    }


    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public double getPrice() { return price; }
    public String getGenre() { return genre; }

    @Override
    public String toString() {
        return title + " by " + author + " (" + publicationYear + "), " + genre + ", $" + price;
    }
}
