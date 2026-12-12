package behavioural.state;

public class RedState implements TrafficLightState{


    @Override
    public void setNextState(TrafficLight next) {
        next.setState(new GreenState());
    }

    @Override
    public void displayCurrentState() {
        System.out.println("RED : STOP");
    }
}
