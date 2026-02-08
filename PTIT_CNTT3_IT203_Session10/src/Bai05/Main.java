package Bai05;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new OfficeStaff("Nguyễn Văn A", 8000000);
        Employee e2 = new Manager("Trần Thị B", 12000000, 5000000);
        printSalary(e1);
        printSalary(e2);
    }
    public static void printSalary(Employee e) {
        System.out.println("Nhân viên: " + e.getName());
        System.out.println("Lương cơ bản: " + e.baseSalary);

        if (e instanceof BonusCalculator) {
            BonusCalculator b = (BonusCalculator) e;
            System.out.println("Thưởng KPI: " + b.getBonus());
        } else {
            System.out.println("Thưởng KPI: Không có");
        }

        System.out.println("Lương thực nhận: " + e.calculateSalary());
        System.out.println("---------------------------");
    }
}
