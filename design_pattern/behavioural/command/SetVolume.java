package behavioural.command;

public class SetVolume implements Command{

    private TV tv;
    private int level;

    public SetVolume(TV tv, int level)
    {
        this.tv = tv;
        this.level = level;
    }

    @Override
    public void execute() {
        tv.setVolume(level);
    }
}
