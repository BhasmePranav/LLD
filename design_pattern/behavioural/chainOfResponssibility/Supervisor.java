package behavioural.chainOfResponssibility;

public class Supervisor extends  Approver{

    @Override
    public void approveLeave(int days) {
        if(days <= 3)
        {
            System.out.println("Leave processed By supervisor ");
        }
        else
        {
            if(next != null)
            {
                next.approveLeave(days);
            }
            else System.out.println("Too long Leave cannot be approved ");
        }

    }
}
