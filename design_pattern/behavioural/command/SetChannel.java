package behavioural.command;

public class SetChannel implements Command
{
    private TV tv;
    private int channel;

    public SetChannel(TV tv, int channel)
    {
        this.tv = tv;
        this.channel = channel;
    }

    @Override
    public void execute() {
        tv.changeChannelTo(channel);
    }
}
