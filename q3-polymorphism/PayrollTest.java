// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 3-Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama", "ST001", 2500),
                new HourlyEmployee("Kojo", "ST002", 20, 170),
                new CommissionEmployee("Akosua", "ST003", 2000, 10000, 0.05),
                new Intern("Yaw", "ST004")
        };
        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.println("\nTotal Payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("10% Bonus for Ama: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("15% Bonus for Ama: GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
