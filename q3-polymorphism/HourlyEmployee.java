// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 3-Polymorphism

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public double calculatePay() {
        double normalHours = Math.min(hoursWorked, 160);
        double overtimeHours = Math.max(hoursWorked - 160, 0);

        return (normalHours * hourlyRate)
                + (overtimeHours * hourlyRate * 1.5);
    }
    @Override
    public String getRole() {
        return "Hourly";
    }
    public double getHoursWorked() {
        return hoursWorked;
    }
}
