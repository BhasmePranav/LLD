package behavioural.state;

public class GreenState implements TrafficLightState {


    @Override
    public void setNextState(TrafficLight next) {
        next.setState(new YellowState());
    }

    @Override
    public void displayCurrentState() {
        System.out.println("GREEN : GO");
    }
}
