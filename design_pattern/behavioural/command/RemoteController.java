package behavioural.command;

public class RemoteController {

    private Command on;
    private Command off;
    private Command volume;
    private Command channel;

    public void setOn(Command on)
    {
        this.on = on;
    }

    public void setOff(Command off)
    {
        this.off = off;
    }

    public void setVolume(Command volume)
    {
        this.volume = volume;
    }

    public void setChannel(Command channel)
    {
        this.channel = channel;
    }

    public void pressOn()
    {
        on.execute();
    }


    public void pressOff()
    {
        off.execute();
    }

    public void pressVolume()
    {
        if (volume != null) {
            volume.execute();
        }
    }

    public void pressChannel()
    {
        if (channel != null) {
            channel.execute();
        }
    }

}
