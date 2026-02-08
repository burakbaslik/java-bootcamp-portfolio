package WeekOne.PartTwo.Homework.Ecommercehomework;

public enum ProductCategory {
    ELECTRONICS(10), CLOTHING(20), GROCERY(30);
    private final int discount;

    ProductCategory(int discount) {
        this.discount = discount;
    }

    public int getDiscount() {
        return discount;
    }
}

