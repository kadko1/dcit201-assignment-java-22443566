// Name: Kwaku Opoku Adomako
// Student ID: 22443566
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Abena Asante", "E001", 4500),
                new HourlyEmployee("Yaw Darko", "E002", 25, 172),
                new CommissionEmployee("Efua Quaye", "E003", 2000, 30000, 0.05),
                new Intern("Nii Lamptey", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}