// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 3-Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        else if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " made sales of GHS " + commission.getSalesTotal();
        }
        else if (e instanceof Intern intern) {
            return intern.getName() + " receives a fixed stipend of GHS " + intern.calculatePay();
        }
        else {
            return e.getName() + " is a salaried employee.";
        }
    }
}
