// 1. Tạo interface BonusEligible
interface BonusEligible {
    double calculateBonus();
}

// 2. Tạo abstract class Employee
abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Các phương thức
    abstract double calculateSalary();

    public void showInfo() {
        System.out.println("Mã NV: " + id + " | Tên NV: " + name);
    }
}

// 3. Tạo lớp FullTimeEmployee kế thừa Employee và implement BonusEligible
class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        // Giả sử tiền thưởng là 10% lương cơ bản
        return baseSalary * 0.10; 
    }
}

// 4. Tạo lớp PartTimeEmployee kế thừa Employee (không có thưởng)
class PartTimeEmployee extends Employee {
    private int workingHour;
    private double hourlyRate; // Thêm mức lương theo giờ để tính toán

    public PartTimeEmployee(int id, String name, int workingHour, double hourlyRate) {
        super(id, name);
        this.workingHour = workingHour;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return workingHour * hourlyRate;
    }
}

// 5. Viết chương trình chính để test
public class Main_ex3 {
    public static void main(String[] args) {
        // Tạo danh sách nhân viên bằng mảng Employee[]
        Employee[] employees = new Employee[2];
        employees[0] = new FullTimeEmployee(101, "Nguyễn Văn A", 15000000.0);
        employees[1] = new PartTimeEmployee(102, "Trần Thị B", 120, 50000.0);

        // Duyệt qua mảng và in thông tin
        for (Employee emp : employees) {
            emp.showInfo();
            
            // In lương (định dạng có dấu phẩy phân cách hàng nghìn cho dễ nhìn)
            System.out.printf("Lương: %,.0f VNĐ\n", emp.calculateSalary());

            // Kiểm tra xem nhân viên có thuộc diện được thưởng không
            if (emp instanceof BonusEligible) {
                // Ép kiểu để gọi phương thức calculateBonus()
                double bonus = ((BonusEligible) emp).calculateBonus();
                System.out.printf("Thưởng: %,.0f VNĐ\n", bonus);
            } else {
                System.out.println("Nhân viên này không thuộc diện nhận thưởng.");
            }
            
            System.out.println("----------------------------------------");
        }
    }
}