public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kojo Owusu", "STF-002", 25.0, 175.0),
            new CommissionEmployee("Esi Boateng", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Yaw Appiah", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee target = staff[2]; // CommissionEmployee example
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n", target.getName(), Payroll.calculateBonus(target));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", target.getName(), Payroll.calculateBonus(target, 15.0));
    }
}