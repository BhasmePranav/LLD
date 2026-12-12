package behavioural.command;

public class TV {

    public void turnOnTV()
    {
        System.out.println("TV turned ON");
    }

    public void turnOffTV()
    {
        System.out.println("TV turned OFF");
    }

    public void setVolume(int limit)
    {
        System.out.println("Volume Set to. "+limit);
    }

    public void changeChannelTo(int channelNo)
    {
        System.out.println("Playing Channel is : "+channelNo);
    }

}
