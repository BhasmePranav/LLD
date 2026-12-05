public class DepartmentHead {

    public static void main(String[] args) {

        Employee manager = new Manager();
        Employee engineer = new Engineer();
        Employee intern = new Intern();

        manager.calculateSalary();
        engineer.calculateSalary();
        intern.calculateSalary();

    }
}
