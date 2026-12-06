package srp;

public class SalaryCalculation {

    private final Double taxRate = 0.10;
    private final Double deduction = 0.02;
    private Double baseSalary;

    public Double calculateSalaryy(Employee employee) {
        baseSalary = getSalaryByRole(employee.getRole());
        double salary = baseSalary;
        double tax = salary * taxRate;
        double deductionAmount = salary * deduction;

        return salary - tax - deductionAmount;
    }

    private Double getSalaryByRole(String role) {

        if(role.equals("Manager"))  return 10000.0;
        else if(role.equals("Engineer"))  return 8000.0;
        return 0.0;
    }
}
