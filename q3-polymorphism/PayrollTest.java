
//Jayden Baidoo | 22433427, Q3 - Polymorphism
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
                new Employee("Ama Mensah", "EMP001", 5000),
                new HourlyEmployee("Kojo Asare", "EMP002", 25, 180),
                new CommissionEmployee("Akosua Boateng", "EMP003", 3000, 20000, 0.05),
                new Intern("Kwame Owusu", "EMP004")
        };

        System.out.println("EMPLOYEE DETAILS");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\nTOTAL PAYROLL");

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println("\nBONUS CALCULATIONS");

        System.out.printf("10%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
