package WeekOne.PartTwo.NesneCalismasi;

public class AreaMain {
    public static void main(String[] args) {
        Circle daire = new Circle(5, "Kırmızı");
        Rectangle dikdortgen = new Rectangle(4, 6, "Mavi");

        Pen kalem = new Pen();

        kalem.drawCircle(daire);
        kalem.drawRectangle(dikdortgen);

        kalem.changeColorCircle("Yeşil", daire);
        kalem.changeColorRectangle("Sarı", dikdortgen);
    }

}
