package behavioural.chainOfResponssibility;

public class HRManager {

    public static void main(String[] args) {

        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver director = new Director();

        supervisor.setNextApprover(manager);
        manager.setNextApprover(director);

        supervisor.approveLeave(3);
        supervisor.approveLeave(6);
        supervisor.approveLeave(13);
        supervisor.approveLeave(33);
    }
}
