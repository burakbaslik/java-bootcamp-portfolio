package WeekOne.PartTwo.Homework.Ecommercehomework;

import java.util.ArrayList;

public class Product {
    static public ArrayList<Product> instances = new ArrayList<>();
    String productName;
    int price;
    ProductCategory productCategory;

    public Product(String productName, int price, ProductCategory productCategory) {
        this.productName = productName;
        this.price = price;
        this.productCategory = productCategory;
        instances.add(this);
    }

    public double getDiscountedPrice() {
        return price * (1 - (productCategory.getDiscount() / 100.0));
    }

    @Override
    public String toString() {
        return productName + " - " + price + "TL";
    }
}
