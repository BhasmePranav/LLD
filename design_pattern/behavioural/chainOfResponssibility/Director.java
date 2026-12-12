package behavioural.chainOfResponssibility;

public class Director extends Approver{


    @Override
    public void approveLeave(int days)
    {
        if(days <= 15)
        {
            System.out.println("Leave is approved by Director ");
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
