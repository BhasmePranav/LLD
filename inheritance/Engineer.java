class Engineer extends Employee{

    public Engineer()
    {

    }

    public Engineer(String name, String empNo) {
        super(name, empNo);
    }

    @Override
    public void calculateSalary()
    {
        System.out.println("Calculating salary of Engineer");
    }


}
