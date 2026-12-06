package srp;

public class HRManager {

    public static void main(String[] args) {

        Employee e1 = new Employee("Pranav", "12345", "Engineer");
        Employee e2 = new Employee("Bhasme", "21232", "Manager");

        SalaryCalculation s = new SalaryCalculation();
        PayslipGenerator p = new PayslipGenerator();
        EmployeeDatabase ed = new EmployeeDatabase();

        Double net1 = s.calculateSalaryy(e1);
        Double net2 = s.calculateSalaryy(e2);

        p.generatePaySlip(e1, net1);
        p.generatePaySlip(e2, net2);

        ed.saveEmployeeToDB(e1);
        ed.saveEmployeeToDB(e2);

    }
}
