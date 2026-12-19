package code;

public class ConsoleNotification implements IObserver{
    @Override
    public void update(String msg) {
        System.out.println("[NOTIFICATION] : "+msg);
    }
}
