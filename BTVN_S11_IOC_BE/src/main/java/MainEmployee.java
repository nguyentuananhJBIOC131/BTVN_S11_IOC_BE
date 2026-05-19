interface BonusEligible {
    double calculateBonus();
}

abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();

    public void showInfo() {
        System.out.println("ID: " + id + " - Tên NV: " + name);
    }
}

class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.10; // Thưởng 10% lương cơ bản
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Loại: Toàn thời gian | Lương cơ bản: " + baseSalary);
    }
}

class PartTimeEmployee extends Employee {
    private int workingHours;
    private double hourlyRate;

    public PartTimeEmployee(int id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Loại: Bán thời gian | Giờ làm: " + workingHours + " | Lương/giờ: " + hourlyRate);
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        // Khởi tạo mảng Employee chứa danh sách nhân viên
        Employee[] employees = new Employee[3];

        employees[0] = new FullTimeEmployee(101, "Nguyễn Văn A", 15000000);
        employees[1] = new PartTimeEmployee(102, "Trần Thị B", 60, 50000);
        employees[2] = new FullTimeEmployee(103, "Lê Văn C", 20000000);

        for (Employee emp : employees) {

            emp.showInfo();

            System.out.println("Lương thực lãnh: " + emp.calculateSalary());

            if (emp instanceof BonusEligible) {
                BonusEligible eligibleEmp = (BonusEligible) emp;
                System.out.println("Tiền thưởng: " + eligibleEmp.calculateBonus());
            } else {
                System.out.println("Tiền thưởng: Không có thưởng");
            }
        }
    }
}