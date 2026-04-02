package Bai_1;

import java.util.Scanner;

public class AdminStaff extends Staff{
    private double bonus;

    public AdminStaff(double baseSalary, String id, String name) {
        super(baseSalary, id, name);
    }

    public AdminStaff(double bonus) {
        this.bonus = bonus;
    }


    public AdminStaff(double baseSalary, String id, String name, double bonus) {
        super(baseSalary, id, name);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public void input(){
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.print("So tien thuong: ");
        bonus = sc.nextDouble();
    }
    public void show(){
        super.show();
        System.out.println("Luong cua nhan vien nay la: " + calculateTotalSalary());
    }
    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if(bonus > 0 ){
            System.out.println("Hieu suat tot");
        }else{
            System.out.println("Hieu suat kem");
        }
    }
}
