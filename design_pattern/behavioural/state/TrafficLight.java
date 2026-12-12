package behavioural.state;

public class TrafficLight {

    private TrafficLightState state;

    public TrafficLight()
    {
        this.state = new RedState();
    }

    public void setState(TrafficLightState state)
    {
        if (state != null) {
            this.state = state;
        }
    }

    public void show()
    {
        state.displayCurrentState();
    }

    public void changeSignal()
    {
        state.setNextState(this);
    }



}
