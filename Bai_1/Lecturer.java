package Bai_1;

import java.util.Scanner;

public class Lecturer extends Staff{
    private double teachingHours;



    public Lecturer(double teachingHours) {
        this.teachingHours = teachingHours;
    }

    public Lecturer(double baseSalary, String id, String name, double teachingHours) {
        super(baseSalary, id, name);
        this.teachingHours = teachingHours;
    }

    public double getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(double teachingHours) {
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000);
    }
    public void input(){
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.print("So gio day hoc");
        teachingHours = sc.nextDouble();
    }
    public void show(){
        super.show();
        System.out.println("Luong cua giao vien nay la: " + calculateTotalSalary());
    }
    @Override
    public void checkPerformance() {
        if(teachingHours > 0 ){
            System.out.println("Hieu suat tot");
        }else{
            System.out.println("Hieu suat kem");
        }
    }
}
