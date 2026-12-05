public class Manager extends Employee{


    public Manager()
    {

    }

    public Manager(String name, String empNo) {
        super(name, empNo);
    }

    @Override
    public void calculateSalary()
    {
        System.out.println("Calculating salary of Manager");
    }

}
