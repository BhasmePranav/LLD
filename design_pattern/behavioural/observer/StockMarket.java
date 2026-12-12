package behavioural.observer;

public interface StockMarket {

    public void subscribe(Observer observer);

    public void unsubscribe(Observer observer);

    public void alert(double amount);
}
