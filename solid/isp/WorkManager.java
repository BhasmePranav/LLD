package isp;

public class WorkManager {

    public static void main(String[] args) {

        Worker h = new HumanWorker();
        Worker r = new RobotWorker();

        EatableWorker ew = new HumanWorker();

        h.work();
        r.work();
        ew.eat();
    }
}
