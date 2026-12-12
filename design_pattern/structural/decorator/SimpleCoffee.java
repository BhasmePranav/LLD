package structural.decorator;

public class SimpleCoffee implements Coffee{


    @Override
    public String getCoffeeDescription() {
        return "This is simple coffee : ";
    }

    @Override
    public Integer getCoffeePrice() {
        return 25;
    }
}
