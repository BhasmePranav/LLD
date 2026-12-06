package isp;

public class HumanWorker implements Worker, EatableWorker, SleepyWorker{


    @Override
    public void eat() {
        System.out.println("Human Worker is Eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human Worker is Sleeping");
    }

    @Override
    public void work() {
        System.out.println("Human Worker is Working");
    }
}
