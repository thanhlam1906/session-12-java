package Bai_1;

import java.util.Scanner;

public abstract class Staff implements ICapability {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff(double baseSalary, String id, String name) {
        this.baseSalary = baseSalary;
        this.id = id;
        this.name = name;
    }

    public Staff() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào tên nhân viên: ");
        name = sc.nextLine();
        System.out.print("Nhập vào id nhân viên: ");
        id = sc.nextLine();
        System.out.println("Nhập vào lương cơ bản: ");
        baseSalary = sc.nextDouble();
    }
    public void show(){
        System.out.println("id: " + id + "name: " + name + "baseSalary: " + baseSalary);
    }
    public abstract double calculateTotalSalary();

}
