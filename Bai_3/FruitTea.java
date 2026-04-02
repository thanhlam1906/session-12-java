package Bai_3;

public class FruitTea extends Drink{

    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc bằng đá với trái cây tươi");
    }

    @Override
    public double applyDiscount(double percentage) {
        return getPrice() * (1 - (percentage/100));

    }
}
