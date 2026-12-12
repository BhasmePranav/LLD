package behavioural.state;

public class RTOPolice {

    public static void main(String[] args) {

        TrafficLight signal = new TrafficLight();

        //signal.setState(new GreenState());
        for(int i = 0;i<7;i++)
        {
            signal.show();
            signal.changeSignal();
        }


    }


}
