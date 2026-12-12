package behavioural.state;

public interface TrafficLightState {

    public void setNextState(TrafficLight next);

    public void displayCurrentState();

}
