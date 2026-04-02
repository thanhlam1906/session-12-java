package Bai_2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Asset> ListAsset = new ArrayList<>();

        while (true){
            System.out.println("\n======= MENU =======");
            System.out.println("1. Nhap thong tin");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem");
            System.out.println("4. Sua gia mua");
            System.out.println("5. Thoat");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Them (1: May tinh, 2: Thiet bi mang");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.println("ID: ");
                    String id = sc.nextLine();
                    System.out.println("name: ");
                    String name = sc.nextLine();
                    System.out.println("Purchase price: ");
                    double purchasePrice = sc.nextDouble();
                    if (type == 1){
                        System.out.println("RAM: ");
                        int ram = sc.nextInt();
                        sc.nextLine();
                        System.out.print("CPU: ");
                        String cpu = sc.nextLine();
                        ListAsset.add(new Computer(id, name, purchasePrice,cpu,ram));
                    } else {
                        System.out.print("Number of Port: ");
                        int port = sc.nextInt();
                        ListAsset.add(new NetworkDevice(id, name, purchasePrice,port));

                    }
                    break;
                case 2:
                    System.out.print("Nhap so nam khau hao : ");
                    int years = sc.nextInt();
                    for (Asset l :ListAsset){
                        l.showValue(years);
                    }
                    break;
                case 3:
                    System.out.println("Tìm kiếm (1: theo mã, 2: theo giá mua > mức): ");
                    int searchType = sc.nextInt();
                    sc.nextLine();
                    if(searchType == 1){
                        System.out.print("Nhập mã: ");
                        String searchCode = sc.nextLine();
                        for(Asset l : ListAsset){
                            if (l.assetCode.equals(searchCode)){
                                System.out.println("Tìm thấy: " + l.name + " giá: " + l.purchasePrice);
                            }
                        }
                    } else{
                        System.out.print("Nhập gia: ");
                        double searchPrice = sc.nextDouble();
                        for(Asset l : ListAsset){
                            if (l.purchasePrice > searchPrice){
                                System.out.println("Tìm thấy: " + l.name + " giá: " + l.purchasePrice);
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.print("nhap ma muon sua: ");
                    String searchId = sc.nextLine();
                    for(Asset l : ListAsset){
                        if(l.assetCode.equals(searchId)){
                            System.out.print("Gia mua mới: ");
                            double updatePrice = sc.nextDouble();
                            l.setPurchasePrice(updatePrice);
                            System.out.println("Thay dôi thanh công");
                        }
                    }
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }

    }
}
