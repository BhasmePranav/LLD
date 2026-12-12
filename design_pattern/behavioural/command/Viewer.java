package behavioural.command;

public class Viewer {

    public static void main(String[] args) {

        TV tv = new TV();

        Command on = new TurnOnTV(tv);
        Command off = new TurnOffTV(tv);
        Command volume = new SetVolume(tv, 7);
        Command channel = new SetChannel(tv, 1212);

        RemoteController remote = new RemoteController();
        remote.setOn(on);
        remote.setOff(off);
        remote.setVolume(volume);
        remote.setChannel(channel);

        remote.pressOn();
        remote.pressOff();
        remote.pressChannel();
        remote.pressVolume();


    }
}
