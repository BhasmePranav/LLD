package behavioural.chainOfResponssibility;

public class Manager extends Approver{


    @Override
    public void approveLeave(int days)
    {
        if(days <= 7)
        {
            System.out.println("Leave is approved by Manager ");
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
