package creational.builder;

public class Manager {

    public static void main(String[] args) {

        Employee e1 = new Employee.Builder("Pranav", "rash@gmail.com").empId("PRAN282").phoneNumber("9067683203").address("Kolhapur").build();

        System.out.println(e1.name+"  "+e1.email+"  "+e1.phoneNumber+"  "+e1.empId+"  "+e1.address);
    }
}
