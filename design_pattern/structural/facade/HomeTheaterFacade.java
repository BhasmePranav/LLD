package structural.facade;

public class HomeTheaterFacade {

    private final Projector projector;
    private final SoundSystem soundSystem;
    private final Lights lights;


    public HomeTheaterFacade()
    {
        projector = new Projector();
        soundSystem = new SoundSystem();
        lights = new Lights();
    }

    public void startMovie()
    {
        projector.on();
        projector.wideScreen();
        soundSystem.soundOn();
        soundSystem.setSound(11);
        lights.lightsOff();
    }


    public  void endMovie()
    {
        projector.off();
        soundSystem.soundOff();
        lights.lightsOn();
    }
}
