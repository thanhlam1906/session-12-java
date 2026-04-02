package Bai_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Staff> staffList = new ArrayList<>();

        while (true){
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật thông tin");
            System.out.println("4. Xóa nhân viên");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Thêm (1: Giảng viên, 2: Nhân viên hành chính): ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Lương cơ bản: ");
                    double baseSalary = sc.nextDouble();

                    if (type == 1) {
                        System.out.print("Số giờ giảng: ");
                        int hours = sc.nextInt();
                        staffList.add(new Lecturer(baseSalary, id, name, hours));
                    } else {
                        System.out.print("Thưởng: ");
                        double bonus = sc.nextDouble();
                        staffList.add(new AdminStaff(baseSalary, id, name, bonus));
                    }
                    break;

                case 2:
                    for (Staff s : staffList) {
                        System.out.println("ID: " + s.getId() + ", Tên: " + s.getName() +
                                ", Lương thực nhận: " + s.calculateTotalSalary());
                        s.checkPerformance();
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String updateId = sc.nextLine();
                    for (Staff s : staffList) {
                        if (s.getId().equals(updateId)) {
                            System.out.print("Tên mới: ");
                            s.name = sc.nextLine();
                            System.out.print("Lương cơ bản mới: ");
                            s.baseSalary = sc.nextDouble();
                            if (s instanceof Lecturer) {
                                System.out.print("Giờ giảng mới: ");
                                ((Lecturer) s).setTeachingHours(sc.nextDouble());
                            } else if (s instanceof AdminStaff) {
                                System.out.print("Thưởng mới: ");
                                ((AdminStaff) s).setBonus(sc.nextDouble());
                            }
                            System.out.println("Cập nhật thành công!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String deleteId = sc.nextLine();
                    staffList.removeIf(s -> s.getId().equals(deleteId));
                    System.out.println("Đã xóa nhân viên có ID: " + deleteId);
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
