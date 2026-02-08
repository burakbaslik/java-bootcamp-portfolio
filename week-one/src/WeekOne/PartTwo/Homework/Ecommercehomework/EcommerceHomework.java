package WeekOne.PartTwo.Homework.Ecommercehomework;

import java.util.Scanner;

public class EcommerceHomework {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ShoppingCard card = new ShoppingCard();

        Product p1 = new Product("Telefon", 150, ProductCategory.ELECTRONICS);
        Product p2 = new Product("Elbise", 200, ProductCategory.CLOTHING);
        Product p3 = new Product("Çikolata", 50, ProductCategory.GROCERY);

        System.out.println("Hangi ürünleri sepete eklemek istersiniz? (Çıkmak için 0 yaz)");

        while (true){
            for (int i = 0; i < Product.instances.size(); i++) {
                System.out.println((i+1) + ". " + Product.instances.get(i));
            }

            System.out.print("Seçiminiz: ");
            int selection = scanner.nextInt();
            if (selection == 0) {
                break;
            } else if (selection >= 1 && selection <= Product.instances.size()) {
                Product selectedProduct = Product.instances.get(selection - 1);
                card.addProduct(selectedProduct);
                System.out.println(selectedProduct.productName + "ürünü sepete eklendi");
            } else {
                System.out.println("Geçersiz seçim. Tekrar gir");
            }
        }

        System.out.println("\nSepet Özeti");
        card.printCart();
    }
}
