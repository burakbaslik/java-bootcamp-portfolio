package WeekOne.PartTwo.Homework.Ecommercehomework;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCard {
    private List<Product> items;

    public ShoppingCard() {
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product){
        items.add(product);
    }

    public double calculateTotalPrice(){
        double total = 0.0;
        for (Product p : items) {
            total += p.getDiscountedPrice();
        }
        return total;
    }

    public void printCart() {
        System.out.println("Sepetiniz:");
        for (Product p : items) {
            System.out.println("- " + p.productName + ": " + p.price + "TL -> İndirimli: " + p.getDiscountedPrice() + "TL");
        }
        System.out.println("Toplam İndirimli Fiyat: " + calculateTotalPrice() + "TL");
    }
}
