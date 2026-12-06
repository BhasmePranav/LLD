package srp;

public class Employee {

    private final String name;
    private final String empId;
    private final String role;



    public Employee(String name, String empId, String role)
    {
        this.name = name;
        this.empId = empId;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getEmpId() {
        return empId;
    }

    public String getRole() {
        return role;
    }
}
