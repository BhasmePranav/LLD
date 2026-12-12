package behavioural.observer;

public class Broker {

    public static void main(String[] args) {

        StockMarket market = new StockMarketImpl();

        Observer john = new EmailNotification();

        Observer bob = new SMSNotification();

        market.subscribe(john);
        market.subscribe(bob);

        market.alert(500.00);

        market.unsubscribe(john);
        market.alert(900.00);

    }
}
