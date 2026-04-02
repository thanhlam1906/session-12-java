package Bai_3;

public class Coffee extends Drink{

    public Coffee(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bang may");
    }

    @Override
    public double applyDiscount(double percentage) {
        return getPrice() * (1 - (percentage/100));
    }
}
