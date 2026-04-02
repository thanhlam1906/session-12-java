package Bai_2;

public class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, String cpu, int ram) {
        super(assetCode, name, purchasePrice);
        this.cpu = cpu;
        this.ram = ram;
    }

    @Override
    public double getMarketValue(int years) {
        double depreciationRate = 0.2;
        return purchasePrice * Math.pow((1 - depreciationRate), years);
    }

    @Override
    public void showValue(int years) {
        System.out.print("Tai san: " + name + " Ma: "+ assetCode + " RAM: " + ram + " CPU: " + cpu + " Gia tri hien tai sau " + years + " nam la : " + getMarketValue(years));
    }
}
