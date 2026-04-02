package Bai_2;

public class NetworkDevice extends Asset{
    private  int numberOfPort;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPort) {
        super(assetCode, name, purchasePrice);
        this.numberOfPort = numberOfPort;
    }

    @Override
    public double getMarketValue(int years) {
        double depreciationRate = 0.1;
        return purchasePrice * Math.pow((1 - depreciationRate), years);
    }

    @Override
    public void showValue(int years) {
        System.out.print("Tai san: " + name + " Ma: "+ assetCode + " So cong cua thiet bi: "+  numberOfPort  + "Gia tri hien tai sau " + years + " nam la : " + getMarketValue(years));

    }
}
