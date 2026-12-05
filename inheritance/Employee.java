public class Employee {

    String name;
    String empNo;

    public Employee()
    {

    }

    public Employee(String name, String empNo)
    {
        this.name = name;
        this.empNo = empNo;
    }

    public void calculateSalary()
    {
        System.out.println("This is basic salary of each employee");
    }


}
