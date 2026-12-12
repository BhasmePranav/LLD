package behavioural.chainOfResponssibility;

public abstract class Approver {

    protected Approver next;

    public Approver setNextApprover(Approver approver)
    {
        this.next = approver;
        return approver;
    }

    abstract public void approveLeave(int days);
}
