public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours.", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f.", c.getName(), c.getSalesTotal());
        }
        if (e instanceof Intern i) {
            return String.format("%s is on a fixed stipend of GHS %.2f.", i.getName(), i.calculatePay());
        }
        return String.format("%s is on a fixed salary.", e.getName());
    }
}