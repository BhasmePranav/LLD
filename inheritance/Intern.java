public class Intern extends Employee{


    public Intern()
    {

    }

    public Intern(String name, String empNo) {
        super(name, empNo);
    }

    @Override
    public void calculateSalary()
    {
        System.out.println("Calculating salary of Intern");
    }

}
