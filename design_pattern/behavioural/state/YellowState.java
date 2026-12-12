package behavioural.state;


public class YellowState implements TrafficLightState{

    @Override
    public void setNextState(TrafficLight next) {
        next.setState(new RedState());
    }

    @Override
    public void displayCurrentState() {
        System.out.println("YELLOW : WAIT");
    }
}
