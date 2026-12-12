package structural.facade;

public class Lights {

    public void lightsOn()
    {
        System.out.println("Lights turned ON");
    }

    public void lightsOff()
    {
        System.out.println("Lights turned OFF");
    }

    public void dim(int level)
    {
        System.out.println("Lights set on "+level);
    }

}
