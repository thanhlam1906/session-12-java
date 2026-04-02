package Bai_3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Drink> listDrink = new ArrayList<>();

        while(true){
            System.out.println("\n ===== MENU ======");
            System.out.println("1.Tạo danh mục đồ uống");
            System.out.println("2.Hiển thị thông tin đồ uống");
            System.out.println("3.Áp dụng mã giảm giá cho danh sách đô uống");
            System.out.println("4.Xóa món khỏi danh mục");
            System.out.println("5.Thống kê ");
            System.out.println("6.Thoát");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Them loai do uong nao (1: coffe, 2: fruit tea)");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    if(type == 1){
                        listDrink.add(new Coffee(id, name , price ));

                    }else{
                        listDrink.add(new FruitTea(id , name , price));
                    }
                    break;
                case 2:
                    for(Drink d : listDrink){
                        System.out.println("id: " + d.getId() + " name: " + d.getName() + " price: " + d.getPrice());
                        d.prepare();
                    }
                    break;
                case 3:
                    System.out.println("Nhap % discount: ");
                    int percentage = sc.nextInt();
                    for(Drink d : listDrink){
                        d.applyDiscount(percentage);
                    }
                    System.out.println("Danh sach sau khi giam gia");
                    for(Drink d : listDrink){
                        System.out.println("id: " + d.getId() + " name: " + d.getName() + " price: " + d.applyDiscount(percentage));
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String deleteId = sc.nextLine();
                    listDrink.removeIf(s -> s.getId().equals(deleteId));
                    System.out.println("Đã xóa nhân viên có ID: " + deleteId);
                    break;
                case 5:
                    int sum = 0;
                    for(Drink d : listDrink){
                        sum += d.getPrice();
                    }
                    double avg = sum/ listDrink.toArray().length;
                    System.out.println("Trung binh tong gia tien trong menu la: " + avg);
                    break;
            }
        }
    }

}
