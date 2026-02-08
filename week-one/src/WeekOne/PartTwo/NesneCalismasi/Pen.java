package WeekOne.PartTwo.NesneCalismasi;

public class Pen {
    public void drawRectangle(Rectangle r) {
        System.out.println("Dikdörtgen Alanı: " + r.getArea());
    }

    public void drawCircle(Circle c) {
        System.out.println("Daire Alanı: " + c.getArea());
    }

    public void changeColorRectangle(String color, Rectangle r) {
        r.color = color;
        System.out.println("Dikdörtgenin yeni rengi: " + r.color);
    }

    public void changeColorCircle(String color, Circle c) {
        c.color = color;
        System.out.println("Dairenin yeni rengi: " + c.color);
    }
}

