package behavioural.observer;

import java.util.*;

public class StockMarketImpl implements StockMarket{

    private final List<Observer> subscriber = new ArrayList<>();
    @Override
    public void subscribe(Observer observer) {
        subscriber.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscriber.remove(observer);
    }

    @Override
    public void alert(double amount) {
        for(Observer observer : subscriber)
        {
            observer.notifiy(amount);
        }
    }
}
