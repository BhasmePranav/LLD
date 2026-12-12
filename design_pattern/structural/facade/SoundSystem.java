package structural.facade;

public class SoundSystem {

    public void soundOn()
    {
        System.out.println("SoundSystem turned ON");
    }

    public void setSound(int level)
    {
        System.out.println("Sound is set on "+level);
    }

    public void soundOff()
    {
        System.out.println("SoundSystem turned OFF");
    }
}
