// Name: Ayitey Joseph Nartey | Student ID:22475425| Question: 2

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akua Owusu", "S001", 4000),
                new HourlyEmployee("Yaw Asante", "H002", 20, 170),
                new CommissionEmployee("Esi Quaye", "C003", 2000, 15000, 0.05),
                new Intern("Kwame Addo", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Default bonus for " + staff[0].getName() + ": GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15% bonus for " + staff[0].getName() + ": GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
